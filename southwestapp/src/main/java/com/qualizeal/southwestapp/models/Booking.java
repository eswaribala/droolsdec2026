package com.qualizeal.southwestapp.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Booking {

    private String bookingId;
    private String customerId;
    private String scheduleId;
    private int numberOfSeats;
    private double totalFare;
    private String status;
}
