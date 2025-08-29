package com.example.orderservice.dao.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;

@Entity
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name="order_items")
@FieldDefaults(level = AccessLevel.PRIVATE)
public class OrderItemEntity {
      @Id
      @GeneratedValue(strategy = GenerationType.IDENTITY)
      Long id;

      @Column(name = "product_id", nullable = false)
      String productId;

      @Column(name = "product_name", nullable = false)
      String productName;

      @Column(name = "price", nullable = false)
      BigDecimal price;

      @Column(name = "quantity", nullable = false)
      int quantity;

      @ManyToOne
      @JoinColumn(name = "order_id")
      private OrderEntity order;

}
