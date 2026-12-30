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
                        "flightClasses",
                        metadata -> HalFormsOptions
                                .inline(List.of("Economy", "Business"))
                                .withMinItems(1L)
                                .withMaxItems(2L)
                )
                .withOptions(
                        FlightRequest.class,
                        "available",
                        metadata -> HalFormsOptions.inline(
                                        HalFormsPromptedValue.of("Available", true),
                                        HalFormsPromptedValue.of("Not Available", false)
                                )
                                .withPromptField("prompt")
                                .withValueField("value")
                                .withMinItems(1L)
                                .withMaxItems(1L)

                )
                .withOptions(
                        FlightRequest.class,
                        "airlineCode",
                        metadata -> HalFormsOptions.remote(
                                        linkTo(FlightOptionsController.class)
                                                .slash("airlines")
                                                .toUri()
                                                .toString()
                                )
                                .withMinItems(1L)
                                .withMaxItems(1L)
                );

    }
}