package com.example.orderservice.client;

import com.example.orderservice.model.dto.UserDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(name = "auth-service", url = "${auth.service.url}")
public interface AuthClient {
    @GetMapping("/api/auth/users/{id}")
    UserDto getUserById(@PathVariable("id") Long id);

    @PostMapping("/api/auth/validate-token")
    void validateToken(@RequestHeader("Authorization") String token);
}