package com.qualizeal.customerservice.clients;

import com.qualizeal.customerservice.dtos.CustomerRequest;
import com.qualizeal.customerservice.dtos.CustomerDecisionResponse;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.web.server.ResponseStatusException;

@Component
@RequiredArgsConstructor
@Slf4j
public class CustomerDecisionClient {

    private final RestClient customerDecisionRestClient;

    public CustomerDecisionResponse checkEligibility(
            CustomerRequest request) {

        log.info(
                "Calling Decision API for Customer {}",
                request.customerId()
        );

        CustomerDecisionResponse response;

        try {

            response = customerDecisionRestClient
                    .post()
                    .uri("/api/v1/decisions/customers/eligibility")
                    .body(request)
                    .retrieve()
                    .body(CustomerDecisionResponse.class);

        } catch (RestClientException ex) {

            log.error("Customer Decision API call failed", ex);

            throw new ResponseStatusException(
                    HttpStatus.SERVICE_UNAVAILABLE,
                    "Customer decision service unavailable",
                    ex
            );
        }

        if (response == null) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_GATEWAY,
                    "Empty decision response"
            );
        }

        log.info(
                "Decision received: Customer={}, Status={}, Version={}",
                response.customerId(),
                response.status(),
                response.ruleVersion()
        );

        return response;
    }
}