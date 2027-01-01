package com.qualizeal.customerdecisionservice.controllers;

import com.qualizeal.customerdecisionservice.dtos.CustomerRequest;
import com.qualizeal.customerdecisionservice.dtos.CustomerDecisionResponse;
import com.qualizeal.customerdecisionservice.services.CustomerDecisionService;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/decisions/customers")
@RequiredArgsConstructor
public class CustomerDecisionController {

    private final CustomerDecisionService service;

    @PostMapping("/eligibility")
    public ResponseEntity<CustomerDecisionResponse> evaluate(
            @Valid @RequestBody CustomerRequest request) {

        return ResponseEntity.ok(
                service.evaluate(request)
        );
    }
}