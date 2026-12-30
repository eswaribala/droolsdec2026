package com.qualizeal.southwestruleunitapp.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FlightRequest {
    @NonNull
    private String airlineCode;
    @NonNull
    private String flightClass;

    private boolean available;
}
