package com.qualizeal.cepapp.meta.lab3;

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

/** Lab 3: stateful Rule Unit with engine-managed event processing. */
@EventProcessing(EventProcessingType.STREAM)
@Clock(ClockType.PSEUDO)
public class PaymentCorrelationUnit implements CepUnitData {
    private final DataStream<BookingEvent> bookingEvents = DataSource.createStream();
    private final DataStream<PaymentEvent> paymentEvents = DataSource.createStream();
    private final DataStream<BookingEvent> unusedBookings = DataSource.createStream();
    private final List<String> alerts = new ArrayList<>();

    public DataStream<BookingEvent> getBookingEvents() { return bookingEvents; }
    @Override public void appendBooking(BookingEvent event) { bookingEvents.append(event); }
    public DataStream<PaymentEvent> getPaymentEvents() { return paymentEvents; }
    @Override public void appendPayment(PaymentEvent event) { paymentEvents.append(event); }
    public DataStream<BookingEvent> getUnusedBookings() { return unusedBookings; }
    @Override public void appendUnusedBooking(BookingEvent event) { unusedBookings.append(event); }
    @Override public List<String> getAlerts() { return alerts; }
}
