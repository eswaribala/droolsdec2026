package com.qualizeal.southwestruleunitapp.configurations;

import com.qualizeal.southwestruleunitapp.dtos.FlightRequest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.hateoas.config.EnableHypermediaSupport;
import org.springframework.hateoas.mediatype.hal.forms.HalFormsConfiguration;
import org.springframework.hateoas.mediatype.hal.forms.HalFormsOptions;
import org.springframework.hateoas.mediatype.hal.forms.HalFormsPromptedValue;

import java.util.List;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;


@Configuration
@EnableHypermediaSupport(type = {
        EnableHypermediaSupport.HypermediaType.HAL,
        EnableHypermediaSupport.HypermediaType.HAL_FORMS
})
public class HypermediaConfig {

    @Bean
    public HalFormsConfiguration halFormsConfiguration() {

        return new HalFormsConfiguration()

                .withOptions(
                        FlightRequest.class,
                        "airlineCode",
                        metadata -> HalFormsOptions
                                .inline(List.of("INDIGO", "SPICEJET", "AIRINDIA", "GOAIR", "VISTARA"))
                                .withMinItems(1L)
                                .withMaxItems(1L)
                )
                .withOptions(
                        FlightRequest.class,
                        "available",
                        metadata -> HalFormsOptions
                                .inline(List.of("true", "false"))
                                .withMinItems(1L)
                                .withMaxItems(1L)

                )
                .withOptions(
                        FlightRequest.class,
                        "flightClass",
                        metadata -> HalFormsOptions
                                .inline(List.of("BUSINESS", "ECONOMY", "FIRST_CLASS"))
                                .withMinItems(1L)
                                .withMaxItems(1L)
                );

    }
}