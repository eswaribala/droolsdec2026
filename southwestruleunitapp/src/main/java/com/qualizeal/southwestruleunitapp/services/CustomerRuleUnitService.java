package com.qualizeal.southwestruleunitapp.services;

import com.qualizeal.southwestruleunitapp.entities.Customer;
import com.qualizeal.southwestruleunitapp.listeners.DecisionTraceListener;
import com.qualizeal.southwestruleunitapp.listeners.DroolsAgendaListener;
import com.qualizeal.southwestruleunitapp.listeners.DroolsFactListener;
import com.qualizeal.southwestruleunitapp.mappers.CustomerMapper;
import com.qualizeal.southwestruleunitapp.models.DecisionTrace;
import com.qualizeal.southwestruleunitapp.ruleunits.CustomerRuleUnit;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.drools.ruleunits.api.RuleUnitInstance;
import org.drools.ruleunits.api.RuleUnitProvider;
import org.drools.ruleunits.api.conf.RuleConfig;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class CustomerRuleUnitService {

    private final CustomerService customerService;
    private final CustomerMapper customerMapper;

    public int evaluateCustomers() {

        // Step 1: Retrieve customers from PostgreSQL
        List<Customer> customers =
                customerService.getAllCustomers();

        // Step 2: Convert entities to DTOs
        List<com.qualizeal.southwestruleunitapp.models.Customer>
                customersList =
                customerMapper.toDTOList(customers);

        log.info("Total customers: {}", customersList.size());

        // Step 3: Create Rule Unit
        CustomerRuleUnit unit = new CustomerRuleUnit();

        // Step 4: Get Rule Unit Provider
        RuleUnitProvider provider = RuleUnitProvider.get();

        // Step 5: Create Rule Configuration
        RuleConfig ruleConfig = provider.newRuleConfig();
        DecisionTraceListener decisionTraceListener =
                new DecisionTraceListener();
        // Step 6: Register Agenda Listener
        ruleConfig.getAgendaEventListeners()
                .add(new DroolsAgendaListener());
        ruleConfig.getAgendaEventListeners()
                .add(decisionTraceListener);
        // Step 7: Register Fact Listener
        ruleConfig.getRuleRuntimeListeners()
                .add(new DroolsFactListener());

        // Step 8: Create Rule Unit Instance
        try (RuleUnitInstance<CustomerRuleUnit> instance =
                     provider.createRuleUnitInstance(
                             unit, ruleConfig)) {

            // Step 9: Populate DataStore
            customersList.forEach(
                    unit.getCustomers()::add
            );

            // Step 10: Execute rules
            int fired = instance.fire();

            log.info("TOTAL RULES FIRED: {}", fired);

            // Step 11: Display evaluated customers
            customersList.forEach(c ->
                    log.info(
                            "Customer ID: {} | DOB: {} | Status: {}",
                            c.getCustomerId(),
                            c.getDob(),
                            c.getStatus()
                    )
            );
            // Display decision trace report
            displayDecisionTrace(
                    decisionTraceListener.getTraces());
            // Step 12: Return rule execution count
            return fired;
        }
    }

    private void displayDecisionTrace(
            List<DecisionTrace> traces) {

        log.info("========== DECISION TRACE REPORT ==========");

        traces.forEach(trace -> {

            log.info("Trace ID       : {}", trace.getTraceId());

            log.info("Customer ID    : {}", trace.getCustomerId());

            log.info("Rule Name      : {}", trace.getRuleName());

            log.info("Previous Status: {}", trace.getPreviousStatus());

            log.info("Current Status : {}", trace.getCurrentStatus());

            log.info("Reason         : {}", trace.getReason());

            log.info("Executed At    : {}", trace.getExecutedAt());

            log.info("Duration       : {} ms",
                    trace.getExecutionTimeMs());

            log.info("------------------------------------------");
        });

        log.info("TOTAL DECISION TRACES: {}", traces.size());
    }
}