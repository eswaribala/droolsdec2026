package com.qualizeal.cepapp.models;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
/** Immutable event payload; all times and durations are milliseconds. */
public final class OperationEvent {
    private final String operationId;
    private final String kind;
    private final long timestamp;
    private final long duration;


}
