package com.qualizeal.southwestruleunitapp.listeners;

import lombok.extern.slf4j.Slf4j;
import org.kie.api.event.rule.DefaultRuleRuntimeEventListener;
import org.kie.api.event.rule.ObjectDeletedEvent;
import org.kie.api.event.rule.ObjectInsertedEvent;
import org.kie.api.event.rule.ObjectUpdatedEvent;

@Slf4j
public class DroolsFactListener
        extends DefaultRuleRuntimeEventListener {

    @Override
    public void objectInserted(ObjectInsertedEvent event) {

        log.info("FACT INSERTED: {}",
                event.getFactHandle());

        log.debug("FACT DATA: {}", event.getObject());
    }

    @Override
    public void objectUpdated(ObjectUpdatedEvent event) {

        log.info("FACT UPDATED: {}",
                event.getFactHandle());

        log.debug("UPDATED DATA: {}", event.getObject());
    }

    @Override
    public void objectDeleted(ObjectDeletedEvent event) {

        log.info("FACT DELETED: {}",
                event.getFactHandle());
    }
}