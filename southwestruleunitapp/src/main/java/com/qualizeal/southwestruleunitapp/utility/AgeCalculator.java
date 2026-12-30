package com.qualizeal.southwestruleunitapp.utility;

import java.time.LocalDate;
import java.time.Period;

public final class AgeCalculator {
    private AgeCalculator() {}
    public static int ageCalculator(LocalDate dob) {
        return ageOn(dob, LocalDate.now());
    }
    public static int ageOn(LocalDate dob, LocalDate asOf) {
        if (dob == null || dob.isAfter(asOf)) return -1;
        return Period.between(dob, asOf).getYears();
    }

}
