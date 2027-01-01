package com.qualizeal.customerservice.controllers;

import com.qualizeal.customerservice.dtos.CustomerRequest;
import com.qualizeal.customerservice.dtos.CustomerDecisionResponse;
import com.qualizeal.customerservice.entities.Customer;
import com.qualizeal.customerservice.services.CustomerService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService service;

    @PostMapping
    public ResponseEntity<CustomerDecisionResponse> register(
            @Valid @RequestBody CustomerRequest request) {

        CustomerDecisionResponse decision =
                service.registerCustomer(request);

        if ("ELIGIBLE".equals(decision.status())) {

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(decision);
        }

        return ResponseEntity
                .unprocessableEntity()
                .body(decision);
    }

    @GetMapping
    public List<Customer> getAllCustomers() {

        return service.getAllCustomers();
    }

    @GetMapping("/{customerId}")
    public Customer getCustomer(
            @PathVariable String customerId) {

        return service.getCustomer(customerId);
    }
}