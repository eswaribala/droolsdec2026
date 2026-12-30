package com.qualizeal.southwestruleunitapp.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Flight {
    private String flightId;
    private String airlineCode;
    private String flightClass;
    private boolean available;
    private String status;
    private String reason;

}
