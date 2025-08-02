package com.order.system.order.service;

import java.util.List;

import com.order.system.order.dto.CustomerDto;

public interface CustomerService {
    
    CustomerDto createCustomer(CustomerDto customerDto);

    List<CustomerDto> getAllCustomers();

    CustomerDto getCustomerById(Long id);

    CustomerDto updateCustomer(Long id, CustomerDto customerDto);

    void deleteCustomer(Long id);
}
