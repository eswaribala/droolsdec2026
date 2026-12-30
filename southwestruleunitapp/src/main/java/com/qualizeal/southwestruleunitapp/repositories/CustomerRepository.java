package com.qualizeal.southwestruleunitapp.repositories;

import com.qualizeal.southwestruleunitapp.entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
