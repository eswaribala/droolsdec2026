package com.qualizeal.southwestapp.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.kie.api.definition.rule.All;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FlightCost {
    private String scheduleId;
    private long baseFare;
    private String status;
    private List<String> reasons = new ArrayList<>();
    private double discountPercentage;
    private double finalFare;
    private double gstAmount;
}
