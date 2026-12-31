package com.qualizeal.southwestruleunitapp.ruleunits;

import com.qualizeal.southwestruleunitapp.models.PerformanceResult;
import com.qualizeal.southwestruleunitapp.services.PerformanceTestService;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;

@Tag("performance")
class CustomerPerformanceTest {

    private static final PerformanceTestService service =
            new PerformanceTestService();

    @BeforeAll
    static void warmUp() {

        System.out.println("WARMING UP RULE ENGINE");

        for (int i = 0; i < 3; i++) {

            service.executePerformanceTest(
                    1000, false);
        }

        System.out.println("WARM-UP COMPLETED");
    }

    @ParameterizedTest(name = "Evaluate {0} customers")
    @ValueSource(ints = {
            100,
            1000,
            10000,
            50000,
            100000
    })
    void shouldEvaluateCustomers(int count) {

        PerformanceResult result =
                service.executePerformanceTest(
                        count, false);

        // Assertion 1: Total customers
        assertThat(result.getTotalCustomers())
                .isEqualTo(count);

        // Assertion 2: No pending customers
        assertThat(result.getPendingCustomers())
                .as("Pending customers")
                .isZero();

        // Assertion 3: No unknown statuses
        assertThat(result.getUnknownStatusCustomers())
                .as("Unexpected statuses: %s",
                        result.getStatusSummary())
                .isZero();

        // Assertion 4: All customers evaluated
        assertThat(
                result.getEligibleCustomers() +
                        result.getIneligibleCustomers()
        )
                .as("Customer status summary: %s",
                        result.getStatusSummary())
                .isEqualTo(count);

        // Assertion 5: Rules executed
        assertThat(result.getRulesFired())
                .isGreaterThan(0);

        // Assertion 6: Valid execution time
        assertThat(result.getExecutionTimeMs())
                .isGreaterThan(0);

        // Assertion 7: Valid throughput
        assertThat(result.getCustomersPerSecond())
                .isGreaterThan(0);

        System.out.println(result);
    }
}