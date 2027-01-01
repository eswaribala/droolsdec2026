package com.qualizeal.customerservice.dtos;

import java.util.List;

public record CustomerDecisionResponse(

        String decisionId,
        String customerId,
        String customerName,
        Integer age,
        String status,
        List<String> reasons,
        String ruleVersion,
        int rulesFired,
        long executionTimeMs

) {}