package com.order.system.order.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.order.system.order.dto.OrderDto;
import com.order.system.order.entity.Order;

@Mapper(componentModel = "spring")
public interface OrderMapper {
    @Mapping(target = "customerId", source = "customer.id")
    @Mapping(target = "productIds", expression = "java(order.getProducts().stream().map(p -> p.getId()).collect(java.util.stream.Collectors.toSet()))")
    OrderDto toDto(Order order);
}

