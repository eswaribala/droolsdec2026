package com.qualizeal.cepapp;

import com.qualizeal.cepapp.meta.CEPRuleUnit;
import com.qualizeal.cepapp.models.*;
import lombok.extern.slf4j.Slf4j;
import org.drools.ruleunits.api.RuleUnitInstance;
import org.drools.ruleunits.api.RuleUnitProvider;
import org.kie.api.runtime.rule.EntryPoint;
import org.kie.api.time.SessionPseudoClock;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
@Slf4j

public final class CepSession implements AutoCloseable {


    private final List<String> alerts = new ArrayList<>();

    public int CepSessionCall(String name,List<BookingEvent> bookingEvents) {

       //step 1 call Rule unit
        CEPRuleUnit cepRuleUnit = new CEPRuleUnit();
        try (RuleUnitInstance<CEPRuleUnit> instance =
                     RuleUnitProvider.get()
                             .createRuleUnitInstance(cepRuleUnit)) {

            bookingEvents.forEach(cepRuleUnit.getBookingEvents()::append);

            // Step 6: Execute rules
            int fired = instance.fire();

            log.info("Rules fired: {}", fired);



            return fired;
        }

    }



    public BookingEvent booking(String id, String customer, int seats, long amount) {
        return new BookingEvent(id, customer, seats, amount, "Economy", LocalTime.now().getNano());
    }

    @Override
    public void close() throws Exception {

    }
}
