package com.qualizeal.southwestruleunitapp.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Customer {
    @Builder.Default
    private long customerId = 0L;
    private LocalDate dob;
    @Builder.Default
    private String status = "PENDING";
}
