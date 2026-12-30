package com.qualizeal.southwestruleunitapp.services;

import com.qualizeal.southwestruleunitapp.entities.Customer;
import com.qualizeal.southwestruleunitapp.mappers.CustomerMapper;
import com.qualizeal.southwestruleunitapp.ruleunits.CustomerRuleUnit;
import lombok.RequiredArgsConstructor;
import org.drools.ruleunits.api.RuleUnitInstance;
import org.drools.ruleunits.api.RuleUnitProvider;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerRuleUnitService {

    private final CustomerService customerService;
    private final CustomerMapper customerMapper;

    public int evaluateCustomers() {
        List<Customer> customers = customerService.getAllCustomers();
        List<com.qualizeal.southwestruleunitapp.models.Customer> customersList=customerMapper.toDTOList(customers);
        CustomerRuleUnit unit = new CustomerRuleUnit();
        customersList.forEach(unit.getCustomers()::add);
        try (RuleUnitInstance<CustomerRuleUnit> instance =
                     RuleUnitProvider.get().createRuleUnitInstance(unit)) {
            int fired = instance.fire();
            System.out.println("Rules fired: " + fired);
            customers.forEach(c -> System.out.printf(
                    "%s | Status: %s%n", c.getCustomerId(), c.getStatus()));
            return fired;
        }
    }


}
