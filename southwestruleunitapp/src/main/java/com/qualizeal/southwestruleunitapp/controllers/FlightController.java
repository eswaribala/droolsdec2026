package com.qualizeal.southwestruleunitapp.controllers;

import com.qualizeal.southwestruleunitapp.dtos.FlightRequest;
import org.springframework.hateoas.MediaTypes;
import org.springframework.hateoas.RepresentationModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@RestController
@RequestMapping("/api/flights")
public class FlightController {
    @GetMapping(
            value = "/v1.0",
            produces = MediaTypes.HAL_FORMS_JSON_VALUE
    )
    public RepresentationModel<?> customerHome() {

        RepresentationModel<?> model =
                new RepresentationModel<>();

        model.add(
                linkTo(methodOn(FlightController.class)
                        .customerHome())
                        .withSelfRel()
                        .andAffordance(
                                afford(methodOn(FlightController.class)
                                        .addFlight(null))
                        )
        );

        return model;
    }
    @PostMapping(
            consumes = "application/json",
            produces = "application/json"
    )
    public ResponseEntity<?> addFlight(@RequestBody FlightRequest flightRequest) {

        return ResponseEntity.status(HttpStatus.CREATED).body(flightRequest);
    }
}
