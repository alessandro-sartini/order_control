package com.order.system.order.dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDateTime;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderDto {

    private Long id;

    private LocalDateTime orderDate;

    @NotNull(message = "CustomerId is required")
    private Long customerId;

    @NotNull(message = "ProductIds are required")
    private Set<Long> productIds;

    private String status;
}
