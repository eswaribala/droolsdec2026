package com.qualizeal.southwestapp.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Schedule {
    private String scheduleId;
    private String flightId;
    private String routeId;
    private int availableSeats;
    private String status;
    private List<String> reasons = new ArrayList<>();
}
