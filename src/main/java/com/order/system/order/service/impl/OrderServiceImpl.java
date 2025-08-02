package com.order.system.order.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import com.order.system.order.dto.OrderDto;
import com.order.system.order.entity.Customer;
import com.order.system.order.entity.Order;
import com.order.system.order.entity.OrderStatus;
import com.order.system.order.entity.Product;
import com.order.system.order.exception.InvalidOrderStatusException;
import com.order.system.order.exception.ResourceNotFoundException;
import com.order.system.order.mapper.OrderMapper;
import com.order.system.order.repository.CustomerRepository;
import com.order.system.order.repository.OrderRepository;
import com.order.system.order.repository.ProductRepository;
import com.order.system.order.service.OrderService;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;
    private final OrderMapper orderMapper;

    @Override
    public OrderDto createOrder(OrderDto orderDto) {
        log.info("Creating order for customer {}", orderDto.getCustomerId());

        Customer customer = customerRepository.findById(orderDto.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));

        Set<Product> products = new HashSet<>(productRepository.findAllById(orderDto.getProductIds()));
        if (products.isEmpty()) {
            throw new ResourceNotFoundException("No products found for the given IDs");
        }

        Order order = Order.builder()
                .orderDate(LocalDateTime.now())
                .customer(customer)
                .products(products)
                .status(OrderStatus.PENDING) // default
                .build();

        return orderMapper.toDto(orderRepository.save(order));
    }

    @Override
    public OrderDto updateOrderStatus(Long id, String status) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + id));

        OrderStatus newStatus;
        try {
            newStatus = OrderStatus.valueOf(status.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new InvalidOrderStatusException("Invalid status: " + status);
        }

        // Verifica regole di transizione
        if (order.getStatus() == OrderStatus.SHIPPED && newStatus == OrderStatus.PENDING) {
            throw new InvalidOrderStatusException("Cannot change status from SHIPPED back to PENDING");
        }
        if (order.getStatus() == OrderStatus.DELIVERED && newStatus != OrderStatus.DELIVERED) {
            throw new InvalidOrderStatusException("Cannot change status after delivery");
        }

        order.setStatus(newStatus);
        return orderMapper.toDto(orderRepository.save(order));
    }

    @Override
    public List<OrderDto> getAllOrders() {
        return orderRepository.findAll()
                .stream()
                .map(orderMapper::toDto)
                .toList();
    }

    @Override
    public OrderDto getOrderById(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found"));
        return orderMapper.toDto(order);
    }

    @Override
    public void deleteOrder(Long id) {
        orderRepository.deleteById(id);
    }
}
