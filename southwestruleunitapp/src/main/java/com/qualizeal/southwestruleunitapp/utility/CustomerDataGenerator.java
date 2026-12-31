package com.qualizeal.southwestruleunitapp.utility;

import com.qualizeal.southwestruleunitapp.models.Customer;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class CustomerDataGenerator {

    public static List<Customer> generateCustomers(int count) {

        List<Customer> customers = new ArrayList<>(count);

        Random random = new Random(100);

        LocalDate today = LocalDate.now();

        for (int i = 1; i <= count; i++) {

            int age = random.nextInt(100) + 1;

            Customer customer = new Customer();

            customer.setDob(today.minusYears(age));

            customer.setStatus("PENDING");



            customers.add(customer);
        }

        return customers;
    }
}