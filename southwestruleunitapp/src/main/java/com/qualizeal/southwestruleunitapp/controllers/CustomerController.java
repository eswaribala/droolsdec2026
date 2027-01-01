package com.qualizeal.southwestruleunitapp.controllers;

import com.qualizeal.southwestruleunitapp.mappers.CustomerMapper;
import com.qualizeal.southwestruleunitapp.services.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.hateoas.MediaTypes;
import org.springframework.hateoas.RepresentationModel;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import com.qualizeal.southwestruleunitapp.models.Customer;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/customers")
@RequiredArgsConstructor
public class CustomerController {
    private final CustomerService customerService;
    private final CustomerMapper customerMapper;
    @GetMapping(
            value = "/v1.0",
            produces = MediaTypes.HAL_FORMS_JSON_VALUE
    )
    public RepresentationModel<?> customerHome() {

        RepresentationModel<?> model =
                new RepresentationModel<>();

        model.add(
                linkTo(methodOn(CustomerController.class)
                        .customerHome())
                        .withSelfRel()
                        .andAffordance(
                                afford(methodOn(CustomerController.class)
                                        .createCustomer(null))
                        )
        );

        return model;
    }
    @PostMapping("/v1.0")
    @PreAuthorize("hasRole('Drools_Developer')")
    //create customer
    public ResponseEntity<?> createCustomer(@RequestBody Customer customer) {
        try {
            com.qualizeal.southwestruleunitapp.entities.Customer customerEntity = customerMapper.toEntity(customer);
            com.qualizeal.southwestruleunitapp.entities.Customer savedCustomer= customerService.saveCustomer(customerEntity);
            return ResponseEntity.ok(savedCustomer);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
