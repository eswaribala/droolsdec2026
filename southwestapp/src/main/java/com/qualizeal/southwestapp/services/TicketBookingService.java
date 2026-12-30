package com.qualizeal.southwestapp.services;

import com.qualizeal.southwestapp.models.Flight;
import com.qualizeal.southwestapp.models.FlightCost;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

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
    public void evaluateBooking(Collection<?> facts) {

        KieSession kieSession =
                kieContainer.newKieSession(
                        "commonValidationStateful");

        try {
            List<String> trace = new ArrayList<>();

            kieSession.setGlobal("trace", trace);

            facts.forEach(kieSession::insert);

            // Reverse order - LIFO
            kieSession.getAgenda()
                    .getAgendaGroup("confirmation")
                    .setFocus();

            kieSession.getAgenda()
                    .getAgendaGroup("pricing")
                    .setFocus();

            kieSession.getAgenda()
                    .getAgendaGroup("validation")
                    .setFocus();

            int fired = kieSession.fireAllRules();

            log.info("Booking rules fired: {}", fired);

            trace.forEach(
                    message -> log.info("{}", message)
            );

            kieSession.getObjects().forEach(
                    fact -> log.info(
                            "Evaluated booking fact: {}", fact)
            );

        } finally {
            kieSession.dispose();
        }
    }

    public void evaluatePromotion(FlightCost flightCost) {

        KieSession kieSession =
                kieContainer.newKieSession(
                        "commonValidationStateful");

        try {
            List<String> trace = new ArrayList<>();

            kieSession.setGlobal("trace", trace);

            kieSession.insert(flightCost);

            // Reverse order - LIFO
            kieSession.getAgenda()
                    .getAgendaGroup("promos")
                    .setFocus();



            int fired = kieSession.fireAllRules();

            log.info("Promotion rules fired: {}", fired);
            log.info("Evaluated promotion fact: {}", flightCost);
            log.info("Final fare after promotion: {}", flightCost.getFinalFare());
            log.info("Discount percentage applied: {}", flightCost.getDiscountPercentage());


            trace.forEach(
                    message -> log.info("{}", message)
            );


            kieSession.getObjects().forEach(
                    fact -> log.info(
                            "Evaluated promotion fact: {}", fact)
            );

        } finally {
            kieSession.dispose();
        }
    }
}