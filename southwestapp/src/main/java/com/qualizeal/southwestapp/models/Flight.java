package com.qualizeal.southwestapp.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Flight {
    private String flightId;
    private String airlineCode;
    private List<String> flightClasses;
    private boolean available;
    private String status;
    private List<String> reasons;
}
