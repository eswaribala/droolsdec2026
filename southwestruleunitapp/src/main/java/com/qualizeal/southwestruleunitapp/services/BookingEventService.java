package com.qualizeal.southwestruleunitapp.services;

import com.qualizeal.southwestruleunitapp.models.BookingEvent;
import com.qualizeal.southwestruleunitapp.ruleunits.BookingEventRuleUnit;
import lombok.extern.slf4j.Slf4j;
import org.drools.ruleunits.api.RuleUnitInstance;
import org.drools.ruleunits.api.RuleUnitProvider;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class BookingEventService {

    public void processBookingEvent(BookingEvent event) {

        BookingEventRuleUnit ruleUnit =
                new BookingEventRuleUnit();

        try (RuleUnitInstance<BookingEventRuleUnit> instance =
                     RuleUnitProvider.get()
                             .createRuleUnitInstance(ruleUnit)) {

            ruleUnit.getBookingEvents().append(event);

            log.info("Booking event received: {}", event);

            int fired = instance.fire();

            log.info("Total rules fired: {}", fired);
        }
    }
}
