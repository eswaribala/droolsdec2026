package com.qualizeal.southwestruleunitapp.services;

import com.qualizeal.southwestruleunitapp.listeners.DroolsAgendaListener;
import com.qualizeal.southwestruleunitapp.listeners.DroolsFactListener;
import com.qualizeal.southwestruleunitapp.models.Customer;
import com.qualizeal.southwestruleunitapp.models.PerformanceResult;
import com.qualizeal.southwestruleunitapp.ruleunits.CustomerRuleUnit;
import com.qualizeal.southwestruleunitapp.utility.CustomerDataGenerator;
import lombok.extern.slf4j.Slf4j;
import org.drools.ruleunits.api.RuleUnitInstance;
import org.drools.ruleunits.api.RuleUnitProvider;
import org.drools.ruleunits.api.conf.RuleConfig;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Slf4j
public class PerformanceTestService {

    public PerformanceResult executePerformanceTest(
            int count,
            boolean enableListeners) {
     /*
        if (count < 1 || count > 100000) {
            throw new IllegalArgumentException(
                    "Count must be between 1 and 100000");
        }
*/
        // Step 1: Generate customers
        List<Customer> customers =
                CustomerDataGenerator.generateCustomers(count);

        log.info("TOTAL CUSTOMERS GENERATED: {}", count);

        // Step 2: Capture initial heap usage
        Runtime runtime = Runtime.getRuntime();

        long memoryBefore =
                runtime.totalMemory() -
                        runtime.freeMemory();

        long totalStart = System.nanoTime();

        // Step 3: Create Rule Unit
        CustomerRuleUnit unit = new CustomerRuleUnit();

        RuleUnitProvider provider =
                RuleUnitProvider.get();

        RuleConfig config = provider.newRuleConfig();

        // Step 4: Register optional listeners
        if (enableListeners) {

            config.getAgendaEventListeners()
                    .add(new DroolsAgendaListener());

            config.getRuleRuntimeListeners()
                    .add(new DroolsFactListener());
        }

        // Step 5: Measure initialization time
        long initializationStart = System.nanoTime();

        try (RuleUnitInstance<CustomerRuleUnit> instance =
                     provider.createRuleUnitInstance(
                             unit, config)) {

            long initializationEnd = System.nanoTime();

            // Step 6: Insert customers
            long insertionStart = System.nanoTime();

            customers.forEach(unit.getCustomers()::add);

            long insertionEnd = System.nanoTime();

            // Step 7: Execute business rules
            long executionStart = System.nanoTime();

            int fired = instance.fire();

            long executionEnd = System.nanoTime();

            long totalEnd = System.nanoTime();

            // Step 8: Capture final heap usage
            long memoryAfter =
                    runtime.totalMemory() -
                            runtime.freeMemory();

            // Step 9: Calculate execution durations
            double initializationTime =
                    toMilliseconds(
                            initializationEnd -
                                    initializationStart);

            double insertionTime =
                    toMilliseconds(
                            insertionEnd -
                                    insertionStart);

            double executionTime =
                    toMilliseconds(
                            executionEnd -
                                    executionStart);

            double totalTime =
                    toMilliseconds(
                            totalEnd - totalStart);

            // Step 10: Group customers by actual status
            Map<String, Long> statusSummary =
                    customers.stream()
                            .collect(Collectors.groupingBy(
                                    c -> c.getStatus() == null
                                            ? "NULL"
                                            : c.getStatus(),
                                    Collectors.counting()
                            ));

            // Step 11: Count customer decisions
            long eligible =
                    statusSummary.getOrDefault(
                            "ELIGIBLE", 0L);

            long ineligible =
                    statusSummary.getOrDefault(
                            "INELIGIBLE", 0L);

            long pending =
                    statusSummary.getOrDefault(
                            "PENDING", 0L);

            long unknown =
                    count - eligible - ineligible - pending;

            // Step 12: Calculate throughput
            double customersPerSecond =
                    totalTime > 0
                            ? count * 1000.0 / totalTime
                            : 0.0;

            double rulesPerSecond =
                    executionTime > 0
                            ? fired * 1000.0 / executionTime
                            : 0.0;

            // Step 13: Calculate approximate heap change
            double memoryUsed =
                    (memoryAfter - memoryBefore)
                            / (1024.0 * 1024.0);

            // Step 14: Construct performance result
            PerformanceResult result =
                    new PerformanceResult(
                            count,
                            fired,
                            eligible,
                            ineligible,
                            pending,
                            unknown,
                            initializationTime,
                            insertionTime,
                            executionTime,
                            totalTime,
                            customersPerSecond,
                            rulesPerSecond,
                            memoryUsed,
                            enableListeners,
                            statusSummary
                    );

            // Step 15: Display performance report
            displayPerformanceReport(result);

            return result;
        }
    }

    private double toMilliseconds(long nanos) {

        return nanos / 1_000_000.0;
    }

    private void displayPerformanceReport(
            PerformanceResult result) {

        log.info("========== PERFORMANCE REPORT ==========");

        log.info("Total Customers       : {}",
                result.getTotalCustomers());

        log.info("Rules Fired           : {}",
                result.getRulesFired());

        log.info("Eligible Customers    : {}",
                result.getEligibleCustomers());

        log.info("Ineligible Customers  : {}",
                result.getIneligibleCustomers());

        log.info("Pending Customers     : {}",
                result.getPendingCustomers());

        log.info("Unknown Status        : {}",
                result.getUnknownStatusCustomers());

        log.info("Initialization Time   : {} ms",
                result.getInitializationTimeMs());

        log.info("Insertion Time        : {} ms",
                result.getInsertionTimeMs());

        log.info("Execution Time        : {} ms",
                result.getExecutionTimeMs());

        log.info("Total Time            : {} ms",
                result.getTotalTimeMs());

        log.info("Customers Per Second  : {}",
                result.getCustomersPerSecond());

        log.info("Rules Per Second      : {}",
                result.getRulesPerSecond());

        log.info("Heap Usage Change     : {} MB",
                result.getMemoryUsedMB());

        log.info("Listeners Enabled     : {}",
                result.isListenersEnabled());

        log.info("Status Summary        : {}",
                result.getStatusSummary());

        log.info("========================================");
    }
}