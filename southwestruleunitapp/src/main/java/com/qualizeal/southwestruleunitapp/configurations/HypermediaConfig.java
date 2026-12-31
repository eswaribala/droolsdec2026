package com.qualizeal.southwestruleunitapp.configurations;

import com.qualizeal.southwestruleunitapp.dtos.FlightRequest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.hateoas.config.EnableHypermediaSupport;
import org.springframework.hateoas.mediatype.hal.forms.HalFormsConfiguration;
import org.springframework.hateoas.mediatype.hal.forms.HalFormsOptions;

import java.util.List;

@Configuration
@EnableHypermediaSupport(type = {
        EnableHypermediaSupport.HypermediaType.HAL,
        EnableHypermediaSupport.HypermediaType.HAL_FORMS
})
public class HypermediaConfig {

    @Bean
    public HalFormsConfiguration halFormsConfiguration() {

        return new HalFormsConfiguration()

                // AIRLINE - SINGLE SELECTION

                .withOptions(
                        FlightRequest.class,
                        "airlineCode",
                        metadata -> HalFormsOptions.inline(
                                        List.of(
                                                "INDIGO",
                                                "SPICEJET",
                                                "AIRINDIA",
                                                "GOAIR",
                                                "VISTARA"
                                        )
                                )
                                .withMinItems(1L)
                                .withMaxItems(1L)
                )

                // AVAILABILITY - BOOLEAN SELECTION

                .withOptions(
                        FlightRequest.class,
                        "available",
                        metadata -> HalFormsOptions.inline(
                                        List.of(
                                                "true",
                                                "false"
                                        )
                                )
                                .withMinItems(1L)
                                .withMaxItems(1L)
                )

                // FLIGHT CLASSES - MULTIPLE SELECTION

                .withOptions(
                        FlightRequest.class,
                        "flightClasses",
                        metadata -> HalFormsOptions.inline(
                                        List.of(
                                                "BUSINESS",
                                                "ECONOMY",
                                                "FIRST_CLASS"
                                        )
                                )
                                .withMinItems(1L)
                                .withMaxItems(3L)
                );
    }
}