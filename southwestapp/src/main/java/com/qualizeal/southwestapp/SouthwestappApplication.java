package com.qualizeal.southwestapp;

import com.qualizeal.southwestapp.models.*;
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
        List<Object> facts = new ArrayList<>();
        facts.addAll(generateRoutes());
        facts.addAll(generateFlights());
        facts.addAll(generateSchedules());
        facts.addAll(generateFlightCosts());

        ticketBookingService.evaluateFacts(facts);
        facts.addAll(generateBookings());
        ticketBookingService.evaluateBooking(facts);
        List<FlightCost> costs = generateFlightCosts();
        costs.forEach(
                ticketBookingService::evaluatePromotion
        );

    }

    public static List<Route> generateRoutes() {
        List<Route> routes = new ArrayList<>();
        routes.add(new Route("R01", "Chennai", "Hyderabad",500,null,new ArrayList<>()));
        routes.add(new Route("R02", "Bangalore", "Chennai",450,null,new ArrayList<>()));
        routes.add(new Route("R03", "Hyderabad", "Delhi",600,null,new ArrayList<>()));
        routes.add(new Route("R04", "Hyderabad", "Chennai",500,null,new ArrayList<>()));
        routes.add(new Route("R05", "Delhi", "Bangalore",600,null,new ArrayList<>()));
        return routes;
    }

    public static  List<Flight> generateFlights() {
        List<Flight> flights = new ArrayList<>();
        //flightid,airlinecode
        flights.add(new Flight("F01", "INDIGO",List.of("Economy","Business"),true,null,new ArrayList<>()));
        flights.add(new Flight("F02", "AIR INDIA",List.of("Economy","Business"),true,null,new ArrayList<>()));
        flights.add(new Flight("F03", "SPICEJET",List.of("Economy","Business"),true,null,new ArrayList<>()));
        flights.add(new Flight("F04", "GO AIR",List.of("Economy","Business"),true,null,new ArrayList<>()));
        flights.add(new Flight("F05", "VISTARA",List.of("Economy","Business"),true,null,new ArrayList<>()));
        return flights;
    }

    public static List<Schedule> generateSchedules() {

        List<Schedule> schedules = new ArrayList<>();

        schedules.add(new Schedule(
                "S01", "F01", "R01", 100,
                null, new ArrayList<>()));

        schedules.add(new Schedule(
                "S02", "F02", "R02", 120,
                null, new ArrayList<>()));

        schedules.add(new Schedule(
                "S03", "F03", "R03", 150,
                null, new ArrayList<>()));

        schedules.add(new Schedule(
                "S04", "F04", "R04", 130,
                null, new ArrayList<>()));

        schedules.add(new Schedule(
                "S05", "F05", "R05", 110,
                null, new ArrayList<>()));

        return schedules;
    }

    public static List<FlightCost> generateFlightCosts() {
        List<FlightCost> flightCosts = new ArrayList<>();
        //scheduleid,baseFare
        flightCosts.add(new FlightCost(
                "S01", 5000L, "NEW",
                new ArrayList<>(), 0, 5000, 0));

        flightCosts.add(new FlightCost(
                "S02", 6000L, "NEW",
                new ArrayList<>(), 0, 6000, 0));

        flightCosts.add(new FlightCost(
                "S03", 7000L, "NEW",
                new ArrayList<>(), 0, 7000, 0));

        flightCosts.add(new FlightCost(
                "S04", 5500L, "NEW",
                new ArrayList<>(), 0, 5500, 0));

        flightCosts.add(new FlightCost(
                "S05", 6500L, "NEW",
                new ArrayList<>(), 0, 6500, 0));
        return flightCosts;

    }
    public static List<Booking> generateBookings() {

        List<Booking> bookings = new ArrayList<>();

        bookings.add(
                new Booking(
                        "B01", "C01", "S01",
                        2, 0, "NEW"
                )
        );

        bookings.add(
                new Booking(
                        "B02", "C02", "S02",
                        3, 0, "NEW"
                )
        );

        return bookings;
    }


}
