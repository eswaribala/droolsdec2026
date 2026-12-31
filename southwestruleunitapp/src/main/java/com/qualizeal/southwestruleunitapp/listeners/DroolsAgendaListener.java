package com.qualizeal.southwestruleunitapp.listeners;

import lombok.extern.slf4j.Slf4j;
import org.kie.api.event.rule.*;

@Slf4j
public class DroolsAgendaListener
        extends DefaultAgendaEventListener {

    @Override
    public void matchCreated(MatchCreatedEvent event) {
        log.info("MATCH CREATED: {}",
                event.getMatch().getRule().getName());
    }

    @Override
    public void matchCancelled(MatchCancelledEvent event) {
        log.info("MATCH CANCELLED: {}",
                event.getMatch().getRule().getName());
    }

    @Override
    public void beforeMatchFired(BeforeMatchFiredEvent event) {
        log.info("BEFORE RULE: {}",
                event.getMatch().getRule().getName());
    }

    @Override
    public void afterMatchFired(AfterMatchFiredEvent event) {
        log.info("AFTER RULE: {}",
                event.getMatch().getRule().getName());

        log.debug("MATCHED FACTS: {}",
                event.getMatch().getObjects());
    }
}
