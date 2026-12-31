package com.qualizeal.cepapp.models;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
/** Immutable event payload; all times and durations are milliseconds. */
public final class PaymentEvent {
    private final String bookingId;
    private final long amount;
    private final long timestamp;


}
