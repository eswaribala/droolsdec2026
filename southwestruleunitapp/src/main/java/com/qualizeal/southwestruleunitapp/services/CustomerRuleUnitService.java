package com.qualizeal.southwestruleunitapp.services;

import com.qualizeal.southwestruleunitapp.entities.Customer;
import com.qualizeal.southwestruleunitapp.ruleunits.CustomerRuleUnit;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerRuleUnitService {

    private final CustomerService customerService;
/*
    public int evaluateCustomers() {
        List<Customer> customers = customerService.getAllCustomers();
        CustomerRuleUnit unit = new CustomerRuleUnit();
        customers.forEach(unit.getCustomers()::add);
        try (RuleUnitInstance<CustomerRuleUnit> instance =
                     RuleUnitProvider.get().createRuleUnitInstance(unit)) {
            int fired = instance.fire();
            System.out.println("Rules fired: " + fired);
            customers.forEach(c -> System.out.printf(
                    "%s | Status: %s%n", c.getCustomerId(), c.getStatus()));
            return fired;
        }
    }

 */
}
