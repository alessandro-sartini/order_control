package com.order.system.order.service.impl;

import com.order.system.order.dto.CustomerDto;
import com.order.system.order.entity.Customer;
import com.order.system.order.exception.ResourceNotFoundException;
import com.order.system.order.mapper.CustomerMapper;
import com.order.system.order.repository.CustomerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CustomerServiceImplTest {

    @Mock
    private CustomerRepository customerRepository;
    @Mock
    private CustomerMapper customerMapper;

    @InjectMocks
    private CustomerServiceImpl customerService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void getCustomerById_ShouldReturnCustomerDto_WhenExists() {
        // arrange
        Customer customer = new Customer(1L, "Mario Rossi", "mario@example.com");
        CustomerDto dto = new CustomerDto(1L, "Mario Rossi", "mario@example.com");

        when(customerRepository.findById(1L)).thenReturn(Optional.of(customer));
        when(customerMapper.toDto(customer)).thenReturn(dto);

        // act
        CustomerDto result = customerService.getCustomerById(1L);

        // assert
        assertNotNull(result);
        assertEquals("Mario Rossi", result.getName());
        assertEquals("mario@example.com", result.getEmail());
        verify(customerRepository, times(1)).findById(1L);
        verify(customerMapper, times(1)).toDto(customer);
    }

    @Test
    void getCustomerById_ShouldThrowException_WhenNotExists() {
        when(customerRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> customerService.getCustomerById(99L));
        verify(customerRepository, times(1)).findById(99L);
    }
}
