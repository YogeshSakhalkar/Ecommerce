package com.example.inventory_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "order-service",path = "/orders")
public interface OrderFeignClient {

    @GetMapping("core/helloOrders")
    String helloOrder();
}
