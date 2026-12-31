package com.qualizeal.cepapp;

import com.qualizeal.cepapp.models.*;
import org.kie.api.runtime.KieContainer;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public final class CepScenarios {
    public static final String BOOKINGS = "BookingStream";
    /**
     * Run one isolated exercise and return its stable console trace.
     */
    public int run(int lab) {

        return new CepSession().CepSessionCall("lab" + lab, lab1());
    }


    private static List<BookingEvent> lab1() {
       //return list of booking events
        List<BookingEvent> bookingEvents = new ArrayList<>();
        bookingEvents.add(new BookingEvent("B001", "C001", 8, 60000, "Economy", LocalTime.now().getNano()));
        bookingEvents.add(new BookingEvent("B002", "C002", 2, 12000, "Economy", LocalTime.now().getNano()));
        bookingEvents.add(new BookingEvent("B003", "C003", 6, 30000, "Economy", LocalTime.now().getNano()));
        bookingEvents.add(new BookingEvent("B004", "C004", 2, 75000, "Economy", LocalTime.now().getNano()));
        return bookingEvents;
    }

}
