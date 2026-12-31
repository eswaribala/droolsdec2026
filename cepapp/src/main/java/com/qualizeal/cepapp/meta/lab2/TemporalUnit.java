package com.qualizeal.cepapp.meta.lab2;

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

/** Lab 2: stateful Rule Unit with engine-managed event processing. */
@EventProcessing(EventProcessingType.STREAM)
@Clock(ClockType.PSEUDO)
public class TemporalUnit implements CepUnitData {
    private final DataStream<BookingEvent> bookingEvents = DataSource.createStream();
    private final DataStream<OperationEvent> operationEvents = DataSource.createStream();
    private final List<String> alerts = new ArrayList<>();

    public DataStream<BookingEvent> getBookingEvents() { return bookingEvents; }
    @Override public void appendBooking(BookingEvent event) { bookingEvents.append(event); }
    public DataStream<OperationEvent> getOperationEvents() { return operationEvents; }
    @Override public void appendOperation(OperationEvent event) { operationEvents.append(event); }
    @Override public List<String> getAlerts() { return alerts; }
}
