package com.qualizeal.southwestruleunitapp.controllers;

import com.qualizeal.southwestruleunitapp.ruleunits.CustomerRuleUnit;
import com.qualizeal.southwestruleunitapp.services.CustomerRuleUnitService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/customer-rule-unit")
@RequiredArgsConstructor
public class CustomerRuleUnitController {
    private final CustomerRuleUnitService customerRuleUnitService;
    @GetMapping("/v1.0/evaluate")
    public int evaluateCustomers() {
        return customerRuleUnitService.evaluateCustomers();
    }

}
