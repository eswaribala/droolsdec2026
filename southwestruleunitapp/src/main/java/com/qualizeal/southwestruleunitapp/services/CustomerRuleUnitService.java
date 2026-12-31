package com.qualizeal.southwestruleunitapp.services;

import com.qualizeal.southwestruleunitapp.entities.Customer;
import com.qualizeal.southwestruleunitapp.listeners.DecisionTraceListener;
import com.qualizeal.southwestruleunitapp.listeners.DroolsAgendaListener;
import com.qualizeal.southwestruleunitapp.listeners.DroolsFactListener;
import com.qualizeal.southwestruleunitapp.mappers.CustomerMapper;
import com.qualizeal.southwestruleunitapp.ruleunits.CustomerRuleUnit;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.drools.ruleunits.api.RuleUnitInstance;
import org.drools.ruleunits.api.RuleUnitProvider;
import org.drools.ruleunits.api.conf.RuleConfig;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class CustomerRuleUnitService {

    private final CustomerService customerService;
    private final CustomerMapper customerMapper;

    public int evaluateCustomers() {

        // Step 1: Retrieve customers from PostgreSQL
        List<Customer> customers =
                customerService.getAllCustomers();

        // Step 2: Convert entities to DTOs
        List<com.qualizeal.southwestruleunitapp.models.Customer>
                customersList =
                customerMapper.toDTOList(customers);

        log.info("Total customers: {}", customersList.size());

        // Step 3: Create Rule Unit
        CustomerRuleUnit unit = new CustomerRuleUnit();

        //rule configuration
        RuleConfig ruleConfig = RuleUnitProvider.get().newRuleConfig();

        //add the listeners
        ruleConfig.getAgendaEventListeners().add(new DroolsAgendaListener());
        ruleConfig.getRuleRuntimeListeners().add(new DroolsFactListener());
        ruleConfig.getAgendaEventListeners().add(new DecisionTraceListener());

        // Step 4: Populate Rule Unit DataStore
        customersList.forEach(unit.getCustomers()::add);

        // Step 5: Create Rule Unit Instance
        try (RuleUnitInstance<CustomerRuleUnit> instance =
                     RuleUnitProvider.get()
                             .createRuleUnitInstance(unit)) {

            // Step 6: Execute rules
            int fired = instance.fire();

            log.info("Rules fired: {}", fired);

            // Step 7: Display evaluated customers
            customersList.forEach(c ->
                    log.info(
                            "Customer ID: {} | DOB: {} | Status: {}",
                            c.getCustomerId(),
                            c.getDob(),
                            c.getStatus()
                    )
            );

            return fired;
        }
    }
}