package com.qualizeal.southwestapp.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Route {
    private String routeId;
    private String origin;
    private String destination;
    private long distance;
    private String status;
    private List<String> reasons = new ArrayList<>();
}
