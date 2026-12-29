package com.qualizeal.southwestapp.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Schedule {
    private String scheduleId;
    private String flightId;
    private String routeId;
    private int availableSeats;
}
