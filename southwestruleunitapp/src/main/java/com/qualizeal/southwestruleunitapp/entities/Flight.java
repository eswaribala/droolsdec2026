package com.qualizeal.southwestruleunitapp.entities;

import com.github.javaparser.metamodel.UnaryExprMetaModel;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@Entity
@Table(name = "flights")
@Data
@AllArgsConstructor
@NoArgsConstructor

public class Flight {
    @Id
    @Column(name = "flight_id")
    private String flightId;
    @Column(name = "airline_code")
    private String airlineCode;
    @Column(name = "flight_class")
    private List<String> flightClasses;
    @Column(name = "available")
    private boolean available;


}

