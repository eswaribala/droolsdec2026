package com.qualizeal.cepapp;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CepappApplication {

    public static void main(String[] args) {
        SpringApplication.run(CepappApplication.class, args);
    }

    @Bean
    CommandLineRunner runner(@Value("${lab:all}") String lab) {
        return args -> {
            if ("interactive".equalsIgnoreCase(lab)) {
                CepConsole.run();
                return;
            }
            CepScenarios scenarios = new CepScenarios();
            if ("all".equalsIgnoreCase(lab)) {
                for (int i = 1; i <= 8; i++)
                    scenarios.run(i).forEach(System.out::println);
            } else {
                int n = Integer.parseInt(lab);
                if (n < 1 || n > 8) throw new IllegalArgumentException("Use --lab=1..8, all, or interactive");
                scenarios.run(n).forEach(System.out::println);
            }
        };
    }
}
