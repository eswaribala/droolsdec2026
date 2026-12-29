package com.qualizeal.southwestapp.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.kie.api.definition.rule.All;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FlightCost {
    private String scheduleId;
    private long baseFare;
}
