package com.qualizeal.customerdecisionservice.services;

import com.qualizeal.customerdecisionservice.models.Customer;
import com.qualizeal.customerdecisionservice.dtos.CustomerRequest;
import com.qualizeal.customerdecisionservice.dtos.CustomerDecisionResponse;
import com.qualizeal.customerdecisionservice.ruleunits.CustomerRuleUnit;

import lombok.extern.slf4j.Slf4j;

import org.drools.ruleunits.api.RuleUnitInstance;
import org.drools.ruleunits.api.RuleUnitProvider;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Service
@Slf4j
public class CustomerDecisionService {

    @Value("${decision.rules.version}")
    private String ruleVersion;

    public CustomerDecisionResponse evaluate(
            CustomerRequest request) {

        long startTime = System.nanoTime();

        // Convert request DTO to Drools fact

        Customer customer = new Customer();

        customer.setCustomerId(request.customerId());
        customer.setCustomerName(request.customerName());
        customer.setDob(request.dob());
        customer.setKycVerified(
                Boolean.TRUE.equals(request.kycVerified())
        );

        customer.setStatus("PENDING");

        // Create Rule Unit

        CustomerRuleUnit unit = new CustomerRuleUnit();

        unit.getCustomers().add(customer);

        int rulesFired;

        // Execute business rules

        try (RuleUnitInstance<CustomerRuleUnit> instance =
                     RuleUnitProvider.get()
                             .createRuleUnitInstance(unit)) {

            rulesFired = instance.fire();
        }

        if ("PENDING".equals(customer.getStatus())) {
            throw new IllegalStateException(
                    "No final decision generated"
            );
        }

        long executionTimeMs =
                TimeUnit.NANOSECONDS.toMillis(
                        System.nanoTime() - startTime
                );

        String decisionId =
                UUID.randomUUID().toString();

        log.info(
                "DecisionId={}, CustomerId={}, Status={}, " +
                        "RuleVersion={}, RulesFired={}, Time={}ms",
                decisionId,
                customer.getCustomerId(),
                customer.getStatus(),
                ruleVersion,
                rulesFired,
                executionTimeMs
        );

        return new CustomerDecisionResponse(
                decisionId,
                customer.getCustomerId(),
                customer.getCustomerName(),
                customer.getAge(),
                customer.getStatus(),
                List.copyOf(customer.getReasons()),
                ruleVersion,
                rulesFired,
                executionTimeMs
        );
    }
}
