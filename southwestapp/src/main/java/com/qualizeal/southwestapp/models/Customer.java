package com.qualizeal.southwestapp.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Customer {
    private long mobileNo;
    private FullName fullName;
    private LocalDate dateOfBirth;
    private int age;
    private boolean kycVerified;
    private String status;
}
