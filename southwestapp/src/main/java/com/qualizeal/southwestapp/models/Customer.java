package com.qualizeal.southwestapp.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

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
    private List<String> reasons;
}
