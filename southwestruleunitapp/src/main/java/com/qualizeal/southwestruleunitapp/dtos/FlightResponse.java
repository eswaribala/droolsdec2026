package com.qualizeal.southwestruleunitapp.dtos;


import org.springframework.hateoas.server.core.Relation;

import java.util.List;
@Relation(
        itemRelation = "flight",
        collectionRelation = "flights"
)
public record FlightResponse(
        String flightId,
        String airlineCode,
        List<String> flightClasses,
        boolean available
) {
}