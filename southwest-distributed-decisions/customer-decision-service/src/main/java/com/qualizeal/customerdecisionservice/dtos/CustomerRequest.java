package com.qualizeal.customerdecisionservice.dtos;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record CustomerRequest(

        @NotBlank
        String customerId,

        @NotBlank
        String customerName,

        LocalDate dob,

        @NotNull
        Boolean kycVerified

) {}