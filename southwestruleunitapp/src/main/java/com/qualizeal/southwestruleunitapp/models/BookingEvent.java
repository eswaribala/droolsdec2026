package com.qualizeal.southwestruleunitapp.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookingEvent {
    private String bookingId;
    private String customerId;
    private String flightClass;
    private int seats;
    private double bookingAmount;
}
