package com.qualizeal.southwestapp;

import com.qualizeal.southwestapp.models.Flight;
import com.qualizeal.southwestapp.models.FlightCost;
import com.qualizeal.southwestapp.models.Route;
import com.qualizeal.southwestapp.models.Schedule;
import com.qualizeal.southwestapp.services.TicketBookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
@RequiredArgsConstructor
public class SouthwestappApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(SouthwestappApplication.class, args);
    }

    private final TicketBookingService ticketBookingService;
    @Override
    public void run(String... args) throws Exception {
        // Code to run on application startup
        ticketBookingService.evaluateFacts(generateRoutes(), generateFlights(), generateSchedules(), generateFlightCosts());

    }

    public static List<Route> generateRoutes() {
        List<Route> routes = new ArrayList<>();
        routes.add(new Route("R01", "Chennai", "Hyderabad",500,null,null));
        routes.add(new Route("R02", "Bangalore", "Chennai",450,null,null));
        routes.add(new Route("R03", "Hyderabad", "Delhi",600,null,null));
        routes.add(new Route("R04", "Hyderabad", "Chennai",500,null,null));
        routes.add(new Route("R05", "Delhi", "Bangalore",600,null,null));
        return routes;
    }

    public static  List<Flight> generateFlights() {
        List<Flight> flights = new ArrayList<>();
        //flightid,airlinecode
        flights.add(new Flight("F01", "INDIGO",true,null,null));
        flights.add(new Flight("F02", "AIR INDIA",true,null,null));
        flights.add(new Flight("F03", "SPICEJET",true,null,null));
        flights.add(new Flight("F04", "GO AIR",true,null,null));
        flights.add(new Flight("F05", "VISTARA",true,null,null));
        return flights;
    }

    public static List<Schedule> generateSchedules() {
        List<Schedule> schedules = new ArrayList<>();
        //scheduleid,routeid,flightid,availableSeats
        schedules.add(new Schedule("S01", "R01", "F01", 100));
        schedules.add(new Schedule("S02", "R02", "F02", 120));
        schedules.add(new Schedule("S03", "R03", "F03", 150));
        schedules.add(new Schedule("S04", "R04", "F04", 130));
        schedules.add(new Schedule("S05", "R05", "F05", 110));
        return schedules;
    }

    public static List<FlightCost> generateFlightCosts() {
        List<FlightCost> flightCosts = new ArrayList<>();
        //scheduleid,baseFare
        flightCosts.add(new FlightCost("S01", 5000));
        flightCosts.add(new FlightCost("S02", 6000));
        flightCosts.add(new FlightCost("S03", 7000));
        flightCosts.add(new FlightCost("S04", 5500));
        flightCosts.add(new FlightCost("S05", 6500));
        return flightCosts;

    }


}
