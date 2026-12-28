package com.qualizeal.southwestapp.controllers;

import com.qualizeal.southwestapp.models.Customer;
import com.qualizeal.southwestapp.services.CustomerEligibilityService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/customers")
@RequiredArgsConstructor
public class CustomerController {
    private final CustomerEligibilityService customerEligibilityService;
    @PostMapping("/check-eligibility")
    public ResponseEntity<String> checkEligibility(@RequestBody Customer customer) {

        String status = customerEligibilityService.checkCustomerEligibility(customer);
        return ResponseEntity.status(HttpStatus.OK).body(status);
    }
}
