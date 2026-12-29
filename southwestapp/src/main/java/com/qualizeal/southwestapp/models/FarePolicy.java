package com.qualizeal.southwestapp.models;

import lombok.NoArgsConstructor;

@NoArgsConstructor
public final class FarePolicy {

    public static boolean isBudgetFare(double fare) {
        return fare>0 && fare <= 150;
    }
}
