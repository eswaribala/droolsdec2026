package com.qualizeal.southwestruleunitapp.listeners;

import com.qualizeal.southwestruleunitapp.models.Customer;
import com.qualizeal.southwestruleunitapp.models.DecisionTrace;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.kie.api.event.rule.AfterMatchFiredEvent;
import org.kie.api.event.rule.BeforeMatchFiredEvent;
import org.kie.api.event.rule.DefaultAgendaEventListener;

import java.time.LocalDateTime;
import java.util.*;

@Slf4j
public class DecisionTraceListener
        extends DefaultAgendaEventListener {

    @Getter
    private final List<DecisionTrace> traces =
            new ArrayList<>();

    private final Map<Customer, String> previousStatuses =
            new IdentityHashMap<>();

    private long startTime;

    @Override
    public void beforeMatchFired(
            BeforeMatchFiredEvent event) {

        startTime = System.nanoTime();

        previousStatuses.clear();

        for (Object fact : event.getMatch().getObjects()) {

            if (fact instanceof Customer customer) {

                previousStatuses.put(
                        customer,
                        customer.getStatus()
                );
            }
        }
    }

    @Override
    public void afterMatchFired(
            AfterMatchFiredEvent event) {

        double duration =
                (System.nanoTime() - startTime)
                        / 1_000_000.0;

        String ruleName =
                event.getMatch().getRule().getName();

        for (Object fact : event.getMatch().getObjects()) {

            if (fact instanceof Customer customer) {

                DecisionTrace trace = new DecisionTrace();

                trace.setTraceId(
                        UUID.randomUUID().toString());

                trace.setCustomerId(
                        String.valueOf(customer.getCustomerId()));

                trace.setRuleName(ruleName);

                trace.setPreviousStatus(
                        previousStatuses.get(customer));

                trace.setCurrentStatus(
                        customer.getStatus());



                trace.setExecutedAt(LocalDateTime.now());

                trace.setExecutionTimeMs(duration);

                traces.add(trace);

                log.info("DECISION TRACE: {}", trace);
            }
        }

        previousStatuses.clear();
    }
}