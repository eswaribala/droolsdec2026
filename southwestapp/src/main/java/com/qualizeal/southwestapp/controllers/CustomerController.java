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
    @PostMapping("/check-eligibility-stateful")
    public ResponseEntity<String> checkEligibility(@RequestBody Customer customer) {

        String status = customerEligibilityService.checkCustomerEligibilityStateful(customer);
        return ResponseEntity.status(HttpStatus.OK).body(status);
    }
    @PostMapping("/check-eligibility-stateless")
    public ResponseEntity<String> checkEligibilityStateless(@RequestBody Customer customer) {

        String status = customerEligibilityService.checkCustomerEligibilityStateless(customer);
        return ResponseEntity.status(HttpStatus.OK).body(status);
    }
}
