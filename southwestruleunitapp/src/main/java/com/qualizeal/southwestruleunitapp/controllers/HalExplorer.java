package com.qualizeal.southwestruleunitapp.controllers;

import org.springframework.hateoas.MediaTypes;
import org.springframework.hateoas.RepresentationModel;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;


@Controller
public class HalExplorer {
    @GetMapping("/explorer")
    public String explorer() {

        return "redirect:/webjars/hal-explorer/2.3.0/index.html";
    }

}
