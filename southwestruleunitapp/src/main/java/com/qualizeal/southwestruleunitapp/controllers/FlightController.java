
package com.qualizeal.southwestruleunitapp.controllers;

import com.qualizeal.southwestruleunitapp.dtos.FlightRequest;
import com.qualizeal.southwestruleunitapp.dtos.FlightResponse;
import com.qualizeal.southwestruleunitapp.services.FlightService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.Link;
import org.springframework.hateoas.MediaTypes;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping(
        value = "/flights",
        produces = {
                MediaTypes.HAL_JSON_VALUE,
                MediaTypes.HAL_FORMS_JSON_VALUE
        }
)
@RequiredArgsConstructor
@Slf4j
public class FlightController {

    private final FlightService flightService;

    // GET ALL FLIGHTS

    @GetMapping
    public CollectionModel<EntityModel<FlightResponse>> getFlights() {

        List<EntityModel<FlightResponse>> flights =
                flightService.getFlights()
                        .stream()
                        .map(this::toFlightModel)
                        .toList();

        Link selfLink = linkTo(
                methodOn(FlightController.class)
                        .getFlights()
        ).withSelfRel()
                .andAffordance(
                        afford(
                                methodOn(FlightController.class)
                                        .createFlight(null)
                        )
                );

        Link getFlightLink = Link.of(
                selfLink.getHref() + "/{flightId}",
                "getFlight"
        );

        log.info("Total flights: {}", flights.size());

        return CollectionModel.of(
                flights,
                selfLink,
                getFlightLink
        ).withFallbackType(
                EntityModel.class,
                FlightResponse.class
        );
    }

    // GET FLIGHT BY ID

    @GetMapping("/{flightId}")
    public EntityModel<FlightResponse> getFlight(
            @PathVariable("flightId") String flightId) {

        return toFlightModel(
                flightService.getFlight(flightId)
        );
    }

    // CREATE FLIGHT

    @PostMapping(consumes = "application/json")
    public ResponseEntity<EntityModel<FlightResponse>> createFlight(
            @Valid @RequestBody FlightRequest request) {

        FlightResponse flight =
                flightService.createFlight(request);

        EntityModel<FlightResponse> model =
                toFlightModel(flight);

        return ResponseEntity
                .created(model.getRequiredLink("self").toUri())
                .body(model);
    }

    // UPDATE FLIGHT

    @PutMapping(
            value = "/{flightId}",
            consumes = "application/json"
    )
    public ResponseEntity<EntityModel<FlightResponse>> updateFlight(
            @PathVariable("flightId") String flightId,
            @Valid @RequestBody FlightRequest request) {

        if (!flightId.equals(request.getFlightId())) {
            return ResponseEntity.badRequest().build();
        }

        FlightResponse flight =
                flightService.updateFlight(flightId, request);

        return ResponseEntity.ok(toFlightModel(flight));
    }

    // DELETE FLIGHT

    @DeleteMapping("/{flightId}")
    public ResponseEntity<Void> deleteFlight(
            @PathVariable("flightId") String flightId) {

        log.info("Deleting flight: {}", flightId);

        flightService.deleteFlight(flightId);

        return ResponseEntity.noContent().build();
    }

    // REUSABLE RESOURCE MODEL

    private EntityModel<FlightResponse> toFlightModel(
            FlightResponse flight) {

        String flightId = flight.flightId();

        Link selfLink = linkTo(
                methodOn(FlightController.class)
                        .getFlight(flightId)
        ).withSelfRel()

                .andAffordance(
                        afford(
                                methodOn(FlightController.class)
                                        .updateFlight(flightId, null)
                        )
                )

                .andAffordance(
                        afford(
                                methodOn(FlightController.class)
                                        .deleteFlight(flightId)
                        )
                );

        Link flightsLink = linkTo(
                methodOn(FlightController.class)
                        .getFlights()
        ).withRel("flights");

        return EntityModel.of(
                flight,
                selfLink,
                flightsLink
        );
    }
}
