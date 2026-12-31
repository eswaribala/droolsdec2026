package com.qualizeal.cepapp;

import com.qualizeal.cepapp.models.*;
import org.kie.api.runtime.KieContainer;

import java.util.ArrayList;
import java.util.List;

public final class CepScenarios {
    public static final String BOOKINGS = "BookingStream";
    /**
     * Run one isolated exercise and return its stable console trace.
     */
    public int run(int lab) {

        return new CepSession().CapSessionCall("lab" + lab, lab1(new CepSession(), new ArrayList<>()));
    }


    private List<BookingEvent> lab1(CepSession s, List<String> out) {
       //return list of booking events
        List<BookingEvent> bookingEvents = new ArrayList<>();
        bookingEvents.add(s.booking("B001", "C001", 8, 60000));
        bookingEvents.add(s.booking("B002", "C002", 2, 12000));
        bookingEvents.add(s.booking("B003", "C003", 6, 30000));
        bookingEvents.add(s.booking("B004", "C004", 2, 75000));
        return bookingEvents;
    }

}
