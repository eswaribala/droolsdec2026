package com.qualizeal.southwestruleunitapp.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PerformanceResult {

    private int totalCustomers;

    private int rulesFired;

    private long eligibleCustomers;

    private long ineligibleCustomers;

    private long pendingCustomers;

    private long unknownStatusCustomers;

    private double initializationTimeMs;

    private double insertionTimeMs;

    private double executionTimeMs;

    private double totalTimeMs;

    private double customersPerSecond;

    private double rulesPerSecond;

    private double memoryUsedMB;

    private boolean listenersEnabled;

    private Map<String, Long> statusSummary;
}