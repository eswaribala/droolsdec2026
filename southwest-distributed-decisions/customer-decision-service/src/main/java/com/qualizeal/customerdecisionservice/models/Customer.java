package com.qualizeal.customerdecisionservice.models;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Customer {

    private String customerId;
    private String customerName;
    private LocalDate dob;
    private Integer age;
    private boolean kycVerified;

    private String status = "PENDING";

    private List<String> reasons = new ArrayList<>();
}