package com.qualizeal.southwestruleunitapp.controllers;

import com.qualizeal.southwestruleunitapp.models.PerformanceResult;
import com.qualizeal.southwestruleunitapp.services.PerformanceTestService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/performance")
@RequiredArgsConstructor
public class PerformanceController {

    private final PerformanceTestService
            performanceTestService;

    @GetMapping("/customers")
    public ResponseEntity<PerformanceResult> testCustomers(

            @RequestParam(defaultValue = "1000")
            int count,

            @RequestParam(defaultValue = "false")
            boolean listeners) {
/*
        if (count < 1 || count > 100000) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Count must be between 1 and 100000"
            );
        }
*/
        PerformanceResult result =
                performanceTestService
                        .executePerformanceTest(
                                count, listeners);

        return ResponseEntity.ok(result);
    }
}