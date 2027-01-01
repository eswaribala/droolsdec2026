package com.qualizeal.customerservice.entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "customers")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Customer {

    @Id
    private String customerId;

    @Column(nullable = false)
    private String customerName;

    private LocalDate dob;

    private Integer age;

    private boolean kycVerified;

    private String status;

    private String decisionId;

    private String ruleVersion;

    private LocalDateTime createdAt;
}