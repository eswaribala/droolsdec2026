package com.qualizeal.southwestruleunitapp.ruleunits;

import com.qualizeal.southwestruleunitapp.models.BookingEvent;
import org.drools.ruleunits.api.DataSource;
import org.drools.ruleunits.api.DataStream;
import org.drools.ruleunits.api.RuleUnitData;

public class BookingEventRuleUnit implements RuleUnitData {

    private DataStream<BookingEvent> bookingEvents= DataSource.createStream();

    public DataStream<BookingEvent> getBookingEvents() {
        return bookingEvents;
    }
}
