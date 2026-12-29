package com.qualizeal.southwestapp;

import com.qualizeal.southwestapp.models.Customer;
import com.qualizeal.southwestapp.models.FullName;
import com.qualizeal.southwestapp.services.CustomerEligibilityService;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Slf4j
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
    @ParameterizedTest
    @CsvFileSource(resources = "/customers.csv", numLinesToSkip = 1)
    public void testRejectionReasons(String mobileNo, String firstName, String lastName, String middleName, String dateOfBirth, boolean kycVerified) {
        customer.setMobileNo(Long.parseLong(mobileNo));
        customer.setFullName(new FullName(firstName, lastName, middleName));
        customer.setDateOfBirth(LocalDate.parse(dateOfBirth));
        customer.setKycVerified(kycVerified);

        customerEligibilityService.checkCustomerEligibilityStateless(customer);
        log.info("Customer: {}, Status: {}, Reasons: {}", customer.getFullName(), customer.getStatus(), customer.getReasons());
        assertFalse(customer.getReasons().isEmpty());
    }

    @Test
    public void TestAgeBoundaryLessThan18() {
        customer.setDateOfBirth(LocalDate.now().minusYears(17));
        String status = customerEligibilityService.checkCustomerEligibilityStateful(customer);
        assertTrue(status.contains("INELIGIBLE"));
    }

}
