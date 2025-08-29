package com.example.orderservice.dao.repository;

import com.example.orderservice.dao.entity.OrderEntity;
import feign.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface OrderRepository extends JpaRepository<OrderEntity, Long> {

    List<OrderEntity> findByUserId(Long userId);

    // OrderRepository interfeysində:
    @Query("SELECT DISTINCT o FROM OrderEntity o JOIN o.items i WHERE i.productId IN :productIds")
    List<OrderEntity> findOrdersByProductIds(@Param("productIds") List<Long> productIds);

    @Query("SELECT DISTINCT o FROM OrderEntity o JOIN o.items i WHERE i.productId IN :productIds")
    List<OrderEntity> findByItemsProductIdIn(@Param("productIds") List<String> productIds);


}
