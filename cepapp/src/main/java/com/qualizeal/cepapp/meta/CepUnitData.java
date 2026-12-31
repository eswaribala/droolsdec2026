package com.qualizeal.cepapp.meta;

import com.qualizeal.cepapp.models.*;
import org.drools.ruleunits.api.RuleUnitData;

import java.util.List;

/** Common simulation boundary; concrete units expose only their own data sources. */
public interface CepUnitData extends RuleUnitData {
    List<String> getAlerts();
    default void appendBooking(BookingEvent event) { throw unsupported("bookingEvents"); }
    default void appendPayment(PaymentEvent event) { throw unsupported("paymentEvents"); }
    default void appendOperation(OperationEvent event) { throw unsupported("operationEvents"); }
    default void appendHeartbeat(HeartbeatEvent event) { throw unsupported("heartbeatEvents"); }
    default void appendUnusedBooking(BookingEvent event) { throw unsupported("unusedBookings"); }
    private IllegalArgumentException unsupported(String stream) {
        return new IllegalArgumentException("Data source not available: " + stream);
    }
}
