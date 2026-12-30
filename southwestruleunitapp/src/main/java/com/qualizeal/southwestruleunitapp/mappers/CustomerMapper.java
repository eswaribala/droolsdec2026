package com.qualizeal.southwestruleunitapp.mappers;

import com.qualizeal.southwestruleunitapp.models.Customer;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CustomerMapper {
    //dtos to entity
    com.qualizeal.southwestruleunitapp.entities.Customer toEntity(Customer customerRequest);
    //entity to dtos
    Customer toDto(com.qualizeal.southwestruleunitapp.entities.Customer customer);
    //entity list to dto list
    List<Customer> toDTOList(java.util.List<com.qualizeal.southwestruleunitapp.entities.Customer> customers);
    //dto list to entity list
    List<com.qualizeal.southwestruleunitapp.entities.Customer> toEntityList(List<Customer> customerRequests);
}
