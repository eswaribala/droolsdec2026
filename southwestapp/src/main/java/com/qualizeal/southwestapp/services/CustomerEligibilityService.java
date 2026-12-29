package com.qualizeal.southwestapp.services;

import com.qualizeal.southwestapp.models.Customer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.drools.core.event.DebugRuleRuntimeEventListener;
import org.drools.core.event.DefaultAgendaEventListener;
import org.drools.core.event.DefaultRuleRuntimeEventListener;
import org.kie.api.event.rule.AfterMatchFiredEvent;
import org.kie.api.event.rule.ObjectDeletedEvent;
import org.kie.api.event.rule.ObjectUpdatedEvent;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;
import org.kie.api.runtime.StatelessKieSession;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class CustomerEligibilityService {
    private final KieContainer kieContainer;

    public String checkCustomerEligibilityStateful(Customer customer) {
        log.info("Checking eligibility for customer: {}", customer.getFullName());
        //int length=String.valueOf(customer.getMobileNo()).length();
        KieSession kieSession = kieContainer
                .newKieSession("customerEligibilityStateful");
        //monitor working memory content before executing rules
        kieSession.addEventListener(new DefaultRuleRuntimeEventListener() {
            @Override
            public void objectInserted(org.kie.api.event.rule.ObjectInsertedEvent event) {
                log.info("Object inserted: {}", event.getObject());
            }
            @Override
            public void objectDeleted(ObjectDeletedEvent event) {
                log.info("Object deleted: {}", event.getOldObject());
            }
            @Override
            public void objectUpdated(ObjectUpdatedEvent event) {
                log.info("Object updated: {}", event.getObject());
            }
        });
        //monitor rules fired
        kieSession.addEventListener(new DefaultAgendaEventListener() {
            @Override
            public void afterMatchFired(AfterMatchFiredEvent event) {
                log.info("Rule fired: {}", event.getMatch().getRule().getName());
            }
        });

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

    public String checkCustomerEligibilityStateless(Customer customer) {
        log.info("Checking eligibility for customer: {}", customer.getFullName());
        StatelessKieSession kieSession = kieContainer
                .newStatelessKieSession("customerEligibilityStateless");

        //show working memory content before executing rules
        kieSession.addEventListener(new DefaultRuleRuntimeEventListener() {
            @Override
            public void objectInserted(org.kie.api.event.rule.ObjectInsertedEvent event) {
                log.info("Object inserted: {}", event.getObject());
            }

            @Override
            public void objectDeleted(ObjectDeletedEvent event) {
                log.info("Object deleted: {}", event.getOldObject());
            }

            @Override
            public void objectUpdated(ObjectUpdatedEvent event) {
                log.info("Object updated: {}", event.getObject());
            }
        });
        kieSession.addEventListener(new DefaultAgendaEventListener() {
            @Override
            public void afterMatchFired(AfterMatchFiredEvent event) {
                log.info("Rule fired: {}", event.getMatch().getRule().getName());
            }
        });

        List<String> reasons = new ArrayList<>();
        customer.setReasons(reasons);
        try {

            kieSession.execute(customer);

        }catch (Exception e){
            log.error("Error checking customer eligibility", e);
        }
        return customer.getStatus() + (customer.getReasons() != null && !customer.getReasons().isEmpty() ? " - Reasons: " + customer.getReasons() : "");
    }

}
