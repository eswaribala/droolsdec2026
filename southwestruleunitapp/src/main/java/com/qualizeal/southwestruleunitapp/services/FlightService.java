package com.qualizeal.southwestruleunitapp.services;

import com.qualizeal.southwestruleunitapp.dtos.FlightRequest;
import com.qualizeal.southwestruleunitapp.dtos.FlightResponse;
import com.qualizeal.southwestruleunitapp.entities.Flight;
import com.qualizeal.southwestruleunitapp.mappers.FlightMapper;
import com.qualizeal.southwestruleunitapp.repositories.FlightRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class FlightService {

    private final FlightRepository flightRepository;
    private final FlightMapper flightMapper;

    // CREATE
    public FlightResponse createFlight(FlightRequest request) {

        if (flightRepository.existsById(request.getFlightId())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Flight already exists"
            );
        }

        Flight flight = flightMapper.toEntity(request);


        Flight savedFlight = flightRepository.save(flight);

        log.info("Flight created: {}", savedFlight);

        return flightMapper.toResponse(savedFlight);
    }

    // READ ALL
    @Transactional(readOnly = true)
    public List<FlightResponse> getFlights() {

        List<Flight> flights = flightRepository.findAll();

        log.info("Total flights: {}", flights.size());

        return flightMapper.toResponseList(flights);
    }

    // READ BY ID
    @Transactional(readOnly = true)
    public FlightResponse getFlight(String flightId) {

        return flightMapper.toResponse( flightRepository.findById(flightId)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Flight not found: " + flightId
                        )
                ));
    }

    // UPDATE
    public FlightResponse updateFlight(
            String flightId,
            FlightRequest request) {

        Flight flight = flightRepository.findById(flightId)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Flight not found: " + flightId
                        )
                );

        if (!flightId.equals(request.getFlightId())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Flight ID cannot be changed"
            );
        }

        flight.setAirlineCode(request.getAirlineCode());

        flight.setFlightClasses(
                new ArrayList<>(request.getFlightClasses())
        );

        flight.setAvailable(request.getAvailable());

        Flight updatedFlight = flightRepository.save(flight);

        log.info("Flight updated: {}", updatedFlight);

        return flightMapper.toResponse(updatedFlight);
    }

    // DELETE
    public void deleteFlight(String flightId) {

        Flight flight = flightRepository.findById(flightId)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Flight not found: " + flightId
                        )
                );

        flightRepository.delete(flight);

        log.info("Flight deleted: {}", flightId);
    }
}