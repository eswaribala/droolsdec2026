package com.qualizeal.customerdecisionservice.ruleunits;


import com.qualizeal.customerdecisionservice.models.Customer;

import org.drools.ruleunits.api.DataSource;
import org.drools.ruleunits.api.DataStore;
import org.drools.ruleunits.api.RuleUnitData;

public class CustomerRuleUnit implements RuleUnitData {

    private final DataStore<Customer> customers =
            DataSource.createStore();

    public DataStore<Customer> getCustomers() {
        return customers;
    }
}