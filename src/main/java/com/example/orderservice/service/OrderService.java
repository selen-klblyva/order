package com.example.orderservice.service;

import com.example.orderservice.client.ProductClient;
import com.example.orderservice.dao.entity.OrderEntity;
import com.example.orderservice.dao.entity.OrderItemEntity;
import com.example.orderservice.dao.repository.OrderRepository;
import com.example.orderservice.mapper.OrderMapper;
import com.example.orderservice.model.dto.*;
import com.example.orderservice.model.enums.OrderStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final ProductClient productClient;
    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;

    public OrderResponse createOrder(OrderCreateRequest request) {
        OrderEntity orderEntity = orderMapper.toEntity(request);
        orderEntity.setUserId(request.getUserId());
        orderEntity.setStatus(OrderStatus.CREATED);

        if (orderEntity.getItems() == null) {
            orderEntity.setItems(new ArrayList<>());
        }

        for (OrderItemEntity item : orderEntity.getItems()) {
            ProductDto product = productClient.getProductById(item.getProductId());
            if (product == null) {
                throw new RuntimeException("Product not found with ID: " + item.getProductId());
            }
            item.setProductName(product.getName());
            item.setPrice(product.getPrice());
            item.setOrder(orderEntity);
        }

        OrderEntity saved = orderRepository.save(orderEntity);
        return orderMapper.toResponse(saved);
    }

    public List<OrderResponse> getOrdersByCustomer(Long customerId) {
        return orderRepository.findByUserId(customerId)
                .stream()
                .map(orderMapper::toResponse)
                .collect(Collectors.toList());
    }

    public List<OrderResponse> getOrdersByMerchant(Long merchantId) {
        // 1. Merchant-ın məhsullarını al
        List<ProductDto> products = productClient.getProductIdsByMerchant(merchantId);

        // 2. Məhsul ID-lərini çıxar (string id olduğunu qeyd etmişsən)
        List<String> productIds = products.stream()
                .map(ProductDto::getId)
                .collect(Collectors.toList());

        // 3. Bu məhsul ID-lərini ehtiva edən sifarişləri tap
        List<OrderEntity> orders = orderRepository.findByItemsProductIdIn(productIds);

        // 4. OrderEntity → OrderResponse çevrilməsi
        return orders.stream()
                .map(orderMapper::toResponse)
                .collect(Collectors.toList());
    }

    public List<OrderResponse> getAllOrders() {
        return orderRepository.findAll()
                .stream()
                .map(orderMapper::toResponse)
                .collect(Collectors.toList());
    }
}


