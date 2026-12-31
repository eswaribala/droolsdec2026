package com.qualizeal.southwestruleunitapp.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FlightRequest {
    @NotBlank(message = "Flight ID is required")
    @Pattern(regexp = "^[A-Z]{2}\\d{3,4}$", message = "Flight ID must be in the format of two uppercase letters followed by 3 or 4 digits")
    private String flightId;
    @NotBlank(message = "Airline code is required")
    private String airlineCode;
    @NotEmpty(message = "Select at least one flight class")
    private List<String> flightClasses;
    @NotNull(message = "Availability is required")
    private Boolean available;
}
