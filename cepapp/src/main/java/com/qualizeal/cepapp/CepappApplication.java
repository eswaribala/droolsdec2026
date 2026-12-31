package com.qualizeal.cepapp;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CepappApplication  implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(CepappApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        CepScenarios scenarios = new CepScenarios();
        //int n = Integer.parseInt(args[0]);
        //if (n < 1 || n > 8) throw new IllegalArgumentException("Use --lab=1..8, all, or interactive");
        scenarios.run(1);        // Your code here
    }
}
