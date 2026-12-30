package com.qualizeal.southwestapp.services;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;
import org.springframework.stereotype.Service;

import java.util.Collection;

@Service
@Slf4j
@RequiredArgsConstructor
public class TicketBookingService {

    private final KieContainer kieContainer;

    public void evaluateFacts(Collection<?> facts) {

        KieSession kieSession =
                kieContainer.newKieSession(
                        "commonValidationStateful");

        try {
            facts.forEach(kieSession::insert);

            log.info("Total facts: {}",
                    kieSession.getFactCount());

            int fired = kieSession.fireAllRules();

            log.info("Total rules fired: {}", fired);

            kieSession.getObjects().forEach(
                    fact -> log.info("Evaluated fact: {}", fact)
            );

        } finally {
            kieSession.dispose();
        }
    }
}