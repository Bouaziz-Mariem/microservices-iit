package com.restaurant.orderservice.client;

import com.restaurant.orderservice.dto.PlatDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "menu-service")
public interface PlatClient {
    
    @GetMapping("/plats/{id}")
    PlatDto afficherById(@PathVariable Long id);
}