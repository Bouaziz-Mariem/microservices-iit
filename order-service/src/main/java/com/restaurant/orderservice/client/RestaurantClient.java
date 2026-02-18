package com.restaurant.orderservice.client;

import com.restaurant.orderservice.dto.RestaurantDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "restaurant-service")
public interface RestaurantClient {
    
    @GetMapping("/restaurants/{id}")
    RestaurantDto afficherById(@PathVariable Long id);
}