package com.example.orderservice.mapper;

import com.example.orderservice.dao.entity.OrderEntity;
import com.example.orderservice.dao.entity.OrderItemEntity;
import com.example.orderservice.model.dto.OrderCreateRequest;
import com.example.orderservice.model.dto.OrderItemResponse;
import com.example.orderservice.model.dto.OrderResponse;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class OrderMapper {

    // 1. OrderCreateRequest → OrderEntity (sadəcə sahə çevirir)
    public OrderEntity toEntity(OrderCreateRequest request) {
        if (request == null) return null;

        OrderEntity order = OrderEntity.builder()
                .userId(request.getUserId())
                .status(request.getStatus())
                .build();

        List<OrderItemEntity> itemEntities = request.getItems().stream()
                .map(itemReq -> OrderItemEntity.builder()
                        .productId(itemReq.getProductId())
                        .quantity(itemReq.getQuantity())
                        .order(order)
                        .build())
                .collect(Collectors.toList());

        order.setItems(itemEntities);
        return order;
    }

    // 2. OrderEntity → OrderResponse
    public OrderResponse toResponse(OrderEntity entity) {
        if (entity == null) return null;

        return OrderResponse.builder()
                .id(entity.getOrderId())
                .customerId(entity.getUserId())
                .createdAt(entity.getCreatedAt())
                .status(entity.getStatus())
                .items(toItemResponseList(entity.getItems()))
                .build();
    }

    private OrderItemResponse toItemResponse(OrderItemEntity entity) {
        return OrderItemResponse.builder()
                .productId(entity.getProductId())
                .productName(entity.getProductName())
                .price(entity.getPrice())
                .quantity(entity.getQuantity())
                .build();
    }

    private List<OrderItemResponse> toItemResponseList(List<OrderItemEntity> entities) {
        if (entities == null) return new ArrayList<>();
        return entities.stream()
                .map(this::toItemResponse)
                .collect(Collectors.toList());
    }
}

