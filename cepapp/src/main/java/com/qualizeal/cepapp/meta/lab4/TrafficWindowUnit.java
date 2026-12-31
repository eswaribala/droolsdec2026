package com.qualizeal.cepapp.meta.lab4;

import com.qualizeal.cepapp.models.*;
import com.qualizeal.cepapp.meta.CepUnitData;
import org.drools.ruleunits.api.DataSource;
import org.drools.ruleunits.api.DataStream;
import org.drools.ruleunits.api.conf.Clock;
import org.drools.ruleunits.api.conf.ClockType;
import org.drools.ruleunits.api.conf.EventProcessing;
import org.drools.ruleunits.api.conf.EventProcessingType;

import java.util.ArrayList;
import java.util.List;

/** Lab 4: stateful Rule Unit with engine-managed event processing. */
@EventProcessing(EventProcessingType.STREAM)
@Clock(ClockType.PSEUDO)
public class TrafficWindowUnit implements CepUnitData {
    private final DataStream<BookingEvent> bookingEvents = DataSource.createStream();
    private final List<String> alerts = new ArrayList<>();

    public DataStream<BookingEvent> getBookingEvents() { return bookingEvents; }
    @Override public void appendBooking(BookingEvent event) { bookingEvents.append(event); }
    @Override public List<String> getAlerts() { return alerts; }
}
