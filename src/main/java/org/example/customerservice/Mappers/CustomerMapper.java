package org.example.customerservice.Mappers;

import org.example.customerservice.Models.Customers;
import org.example.customerservice.ResponseDTO.CustomerResponseDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CustomerMapper {
    CustomerResponseDTO CustomerToCustomerResponse(Customers customer);
}
