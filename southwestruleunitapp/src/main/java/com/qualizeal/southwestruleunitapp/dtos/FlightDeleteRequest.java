package com.qualizeal.southwestruleunitapp.dtos;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FlightDeleteRequest {

    @NotBlank(message = "Flight ID is required")
    private String flightId;
}

