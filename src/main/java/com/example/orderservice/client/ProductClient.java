package com.example.orderservice.client;

import com.example.orderservice.model.dto.ProductDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "product-service", url = "${product.service.url}")
public interface ProductClient {

    @GetMapping("api/products/merchant/{merchantId}")
    List<ProductDto> getProductIdsByMerchant(@PathVariable("merchantId") Long merchantId);

    @GetMapping("/api/products/{productId}")
    ProductDto getProductById(@PathVariable("productId") String productId);
}
