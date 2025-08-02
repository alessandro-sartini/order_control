package com.order.system.order.mapper;

import org.mapstruct.Mapper;

import com.order.system.order.dto.CustomerDto;
import com.order.system.order.entity.Customer;

@Mapper(componentModel = "spring")
public interface CustomerMapper {
    
    CustomerDto toDto(Customer customer);

    Customer toEntity(CustomerDto customerDto);
}
