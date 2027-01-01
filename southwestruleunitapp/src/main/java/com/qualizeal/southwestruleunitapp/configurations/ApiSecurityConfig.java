package com.qualizeal.southwestruleunitapp.configurations;

import jakarta.servlet.DispatcherType;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpMethod;

import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;

import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class ApiSecurityConfig {

    // Convert Keycloak roles into Spring Security authorities

    @Bean
    public JwtAuthenticationConverter jwtAuthenticationConverter(
            JwtRoleConverter roleConverter) {

        JwtAuthenticationConverter converter =
                new JwtAuthenticationConverter();

        converter.setJwtGrantedAuthoritiesConverter(
                roleConverter);

        return converter;
    }

    // 1. Business REST API Security

    @Bean
    @Order(1)
    public SecurityFilterChain apiSecurity(
            HttpSecurity http,
            JwtAuthenticationConverter converter)
            throws Exception {

        http
                .securityMatcher(
                        "/api/**",
                        "/customers/**",
                        "/customer-rule-unit/**",
                        "/flights/**"
                )

                .csrf(csrf -> csrf.disable())

                .sessionManagement(session ->
                        session.sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS))

                .authorizeHttpRequests(auth -> auth

                        // Security test endpoints

                        .requestMatchers("/api/security/**")
                        .authenticated()

                        // Customer Rule Unit Evaluation

                        .requestMatchers(
                                HttpMethod.GET,
                                "/customer-rule-unit/v1.0/evaluate")
                        .hasAnyRole(
                                "Drools_Developer",
                                "Drools_Manager")

                        // Start Order Process

                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/order/start")
                        .hasRole("Drools_Developer")

                        // View Customers

                        .requestMatchers(
                                HttpMethod.GET,
                                "/customers/v1.0/**")
                        .hasAnyRole(
                                "Drools_Developer",
                                "Drools_Manager",
                                "PAYMENT_OFFICER",
                                "SUPPORT_ENGINEER",
                                "AUDITOR")

                        // Existing customer authorization

                        .requestMatchers("/customers/v1.0/**")
                        .hasRole("Drools_Developer")

                        // Deny unconfigured API endpoints

                        .anyRequest().denyAll()
                )

                .oauth2ResourceServer(oauth2 ->
                        oauth2.jwt(jwt ->
                                jwt.jwtAuthenticationConverter(
                                        converter)));

        return http.build();
    }

    // 2. Camunda and HAL Explorer Security

    @Bean
    @Order(2)
    public SecurityFilterChain camundaSecurity(
            HttpSecurity http) throws Exception {

        http
                .securityMatcher(
                        "/camunda",
                        "/camunda/**",
                        "/forms/**",
                        "/explorer",
                        "/webjars/hal-explorer/**"
                )

                .authorizeHttpRequests(auth ->
                        auth.anyRequest().permitAll())

                .csrf(csrf -> csrf.disable())

                .requestCache(cache -> cache.disable());

        return http.build();
    }

    // 3. Swagger and OpenAPI Security

    @Bean
    @Order(3)
    public SecurityFilterChain swaggerSecurity(
            HttpSecurity http) throws Exception {

        http
                .securityMatcher(
                        "/swagger-ui.html",
                        "/swagger-ui/**",
                        "/v3/api-docs",
                        "/v3/api-docs/**"
                )

                .authorizeHttpRequests(auth ->
                        auth.anyRequest().permitAll());

        return http.build();
    }

    // 4. Default Security

    @Bean
    @Order(4)
    public SecurityFilterChain defaultSecurity(
            HttpSecurity http) throws Exception {

        http
                .authorizeHttpRequests(auth -> auth

                        .dispatcherTypeMatchers(
                                DispatcherType.ERROR)
                        .permitAll()

                        .anyRequest().denyAll()
                )

                .requestCache(cache -> cache.disable());

        return http.build();
    }
}