package com.qualizeal.southwestapp.services;

import com.qualizeal.southwestapp.models.Customer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class CustomerEligibilityService {
    private final KieContainer kieContainer;

    public String checkCustomerEligibility(Customer customer) {
        log.info("Checking eligibility for customer: {}", customer.getFullName());
        KieSession kieSession = kieContainer
                .newKieSession("customerEligibilityStateless");
        List<String> reasons = new ArrayList<>();
        customer.setReasons(reasons);
        try {
            kieSession.insert(customer);
            int rulesFired = kieSession.fireAllRules();
            log.info("Rules Fired: {}", rulesFired);
        }catch (Exception e){
            log.error("Error checking customer eligibility", e);
        } finally {
            kieSession.dispose();
        }
        return customer.getStatus() + (customer.getReasons() != null && !customer.getReasons().isEmpty() ? " - Reasons: " + customer.getReasons() : "");
    }

}
