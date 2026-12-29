package com.qualizeal.southwestapp.utility;

import com.qualizeal.southwestapp.SouthwestappApplication;
import com.qualizeal.southwestapp.models.Flight;

import java.util.List;

public class FlightHelper {

    private static List<Flight> flights;
    public FlightHelper (){
        flights= SouthwestappApplication.generateFlights();
    }

    public static boolean checkDuplicateFlightId(String flightId) {
        return flights.stream()
                            .anyMatch(flight -> flight.getFlightId().equals(flightId));
    }
}
