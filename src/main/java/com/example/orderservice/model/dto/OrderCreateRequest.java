package com.example.orderservice.model.dto;

import com.example.orderservice.model.enums.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderCreateRequest {
    private Long userId;
    private Long customerId;
    private List<OrderItemCreateRequest> items;
    private OrderStatus status;
}
