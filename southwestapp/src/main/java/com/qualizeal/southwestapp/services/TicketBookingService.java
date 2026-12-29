package com.qualizeal.southwestapp.services;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class TicketBookingService {

    private final KieContainer kieContainer;

    public void evaluateFacts(Object... facts) {

        KieSession kieSession =
                kieContainer.newKieSession(
                        "commonValidationStateful");

        try {

            for (Object fact : facts) {

                if (fact != null) {
                    log.info("Inserting fact: {}", fact);
                    kieSession.insert(fact);
                }
            }

            log.info("Total facts: {}",
                    kieSession.getFactCount());

            int rulesFired = kieSession.fireAllRules();

            log.info("Total rules fired: {}", rulesFired);

            kieSession.getObjects().forEach(fact ->
                    log.info("Evaluated fact: {}", fact));

        } finally {
            kieSession.dispose();
        }
    }
}