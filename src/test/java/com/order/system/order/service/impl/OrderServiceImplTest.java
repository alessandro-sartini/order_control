package com.order.system.order.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.order.system.order.dto.OrderDto;
import com.order.system.order.entity.Customer;
import com.order.system.order.entity.Order;
import com.order.system.order.entity.OrderStatus;
import com.order.system.order.entity.Product;
import com.order.system.order.exception.ResourceNotFoundException;
import com.order.system.order.mapper.OrderMapper;
import com.order.system.order.repository.CustomerRepository;
import com.order.system.order.repository.OrderRepository;
import com.order.system.order.repository.ProductRepository;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class OrderServiceImplTest {

    @Mock
    private OrderRepository orderRepository;
    @Mock
    private CustomerRepository customerRepository;
    @Mock
    private ProductRepository productRepository;
    @Mock
    private OrderMapper orderMapper;

    @InjectMocks
    private OrderServiceImpl orderService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void createOrder_ShouldReturnOrderDto_WhenValidData() {
        // dati finti
        OrderDto orderDto = OrderDto.builder()
                .customerId(1L)
                .productIds(Set.of(1L))
                .build();

        Customer customer = new Customer(1L, "Mario Rossi", "mario@example.com");
        Product product = new Product(1L, "Laptop", "desc", 1000.0, 2);

        Order order = Order.builder()

                .id(10L)
                .customer(customer)
                .products(Set.of(product))
                .status(OrderStatus.PENDING)
                .build();

        OrderDto expectedDto = OrderDto.builder()
                .id(10L)
                .customerId(1L)
                .productIds(Set.of(1L))
                .status("PENDING")
                .build();

        // comportamento finto dei repository e mapper
        when(customerRepository.findById(1L)).thenReturn(Optional.of(customer));
        when(productRepository.findAllById(orderDto.getProductIds())).thenReturn(List.of(product));
        when(orderRepository.save(any(Order.class))).thenReturn(order);
        when(orderMapper.toDto(any(Order.class))).thenReturn(expectedDto);

        // esecuzione del metodo
        OrderDto result = orderService.createOrder(orderDto);

        // verifiche
        assertNotNull(result);
        assertEquals(10L, result.getId());
        assertEquals("PENDING", result.getStatus());
        verify(orderRepository, times(1)).save(any(Order.class));
    }

    @Test
    void createOrder_ShouldThrowException_WhenCustomerNotFound() {
        OrderDto orderDto = OrderDto.builder()
                .customerId(999L)
                .productIds(Set.of(1L))
                .build();

        when(customerRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> orderService.createOrder(orderDto));
    }
}
