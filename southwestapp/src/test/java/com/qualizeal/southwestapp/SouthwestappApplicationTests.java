package com.qualizeal.southwestapp;

import com.qualizeal.southwestapp.models.Customer;
import com.qualizeal.southwestapp.models.FullName;
import com.qualizeal.southwestapp.services.CustomerEligibilityService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class SouthwestappApplicationTests {
    @Autowired
    private CustomerEligibilityService customerEligibilityService;

    private Customer customer;
    @BeforeEach
    public void setup() {
        customer = new Customer();
        customer.setFullName(new FullName("Ravi", "Kumar",""));
        customer.setDateOfBirth(LocalDate.of(1990, 1, 1));
        customer.setMobileNo(1234567890L);
        customer.setKycVerified(true);
    }

    @Test
    public void testEligibleCustomer() {
        String status = customerEligibilityService.checkCustomerEligibilityStateful(customer);
        assertTrue(status.contains("ELIGIBLE"));
    }
   @Test
   public void testIneligibleCustomer() {
        customer.setKycVerified(false);
        String status = customerEligibilityService.checkCustomerEligibilityStateful(customer);
        assertTrue(status.contains("INELIGIBLE"));
    }

}
