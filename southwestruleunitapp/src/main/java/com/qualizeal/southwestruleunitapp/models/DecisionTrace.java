package com.qualizeal.southwestruleunitapp.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DecisionTrace {

    private String traceId;
    private String customerId;
    private String ruleName;
    private String previousStatus;
    private String currentStatus;
    private String reason;
    private LocalDateTime executedAt;
    private double executionTimeMs;
}