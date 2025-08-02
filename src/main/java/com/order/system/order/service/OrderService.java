package com.order.system.order.service;

import java.util.List;

import com.order.system.order.dto.OrderDto;

public interface OrderService {
    OrderDto createOrder(OrderDto orderDto);

    List<OrderDto> getAllOrders();

    OrderDto getOrderById(Long id);

    void deleteOrder(Long id);

    OrderDto updateOrderStatus(Long id, String status);
}
