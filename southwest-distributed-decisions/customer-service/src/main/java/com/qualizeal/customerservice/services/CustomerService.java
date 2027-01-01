package com.qualizeal.customerservice.services;

import com.qualizeal.customerservice.clients.CustomerDecisionClient;
import com.qualizeal.customerservice.dtos.CustomerRequest;
import com.qualizeal.customerservice.dtos.CustomerDecisionResponse;
import com.qualizeal.customerservice.entities.Customer;
import com.qualizeal.customerservice.repositories.CustomerRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class CustomerService {

    private final CustomerRepository repository;

    private final CustomerDecisionClient decisionClient;

    public CustomerDecisionResponse registerCustomer(
            CustomerRequest request) {

        // Step 1: Check duplicate customer

        if (repository.existsById(request.customerId())) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Customer already exists"
            );
        }

        // Step 2: Invoke remote Decision API

        CustomerDecisionResponse decision =
                decisionClient.checkEligibility(request);

        // Step 3: Process business decision

        if ("ELIGIBLE".equals(decision.status())) {

            Customer customer = new Customer();

            customer.setCustomerId(request.customerId());
            customer.setCustomerName(request.customerName());
            customer.setDob(request.dob());
            customer.setAge(decision.age());

            customer.setKycVerified(
                    Boolean.TRUE.equals(request.kycVerified())
            );

            customer.setStatus(decision.status());
            customer.setDecisionId(decision.decisionId());
            customer.setRuleVersion(decision.ruleVersion());
            customer.setCreatedAt(LocalDateTime.now());

            repository.save(customer);

            log.info(
                    "Customer {} registered successfully",
                    customer.getCustomerId()
            );

        } else if ("INELIGIBLE".equals(decision.status())) {

            log.warn(
                    "Registration rejected for Customer {}",
                    request.customerId()
            );

        } else {

            throw new ResponseStatusException(
                    HttpStatus.BAD_GATEWAY,
                    "Unexpected decision status"
            );
        }

        return decision;
    }

    public List<Customer> getAllCustomers() {

        return repository.findAll();
    }

    public Customer getCustomer(String customerId) {

        return repository.findById(customerId)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Customer not found"
                        )
                );
    }
}