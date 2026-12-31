package com.qualizeal.cepapp.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.kie.api.definition.rule.All;

@Data
@AllArgsConstructor
/** Immutable event payload; all times and durations are milliseconds. */
public final class BookingEvent {
    private final String bookingId;
    private final String customerId;
    private final int seats;
    private final long bookingAmount;
    private final String flightClass;
    private final long timestamp;


}
