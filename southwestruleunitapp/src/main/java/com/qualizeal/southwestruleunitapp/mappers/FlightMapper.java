package com.qualizeal.southwestruleunitapp.mappers;

import com.qualizeal.southwestruleunitapp.dtos.FlightRequest;
import com.qualizeal.southwestruleunitapp.dtos.FlightResponse;
import com.qualizeal.southwestruleunitapp.entities.Flight;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface FlightMapper {

    Flight toEntity(FlightRequest flightRequest);

    FlightResponse toResponse(Flight flight);

    List<Flight> toEntityList(List<FlightRequest> flightRequests);
    List<FlightResponse> toResponseList(List<Flight> flights);
}
