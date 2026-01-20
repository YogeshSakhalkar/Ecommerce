package com.example.order_service.controller;

import com.example.order_service.client.InventoryOpenFeignClient;
import com.example.order_service.dto.OrderRequestDto;
import com.example.order_service.service.OrderService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Slf4j
@RequestMapping("/core")
public class OrderController {

    private final OrderService orderService;
    private final InventoryOpenFeignClient inventoryOpenFeignClient;

    public OrderController(OrderService orderService, InventoryOpenFeignClient inventoryOpenFeignClient) {
        this.orderService = orderService;
        this.inventoryOpenFeignClient = inventoryOpenFeignClient;
    }

    @GetMapping("/helloOrders")
    public String helloOrder(){
        return "Hello from order service";
    }

    @GetMapping
    public ResponseEntity<List<OrderRequestDto>> getAllOrder(HttpServletRequest httpServletRequest){
        //log.info("fetching all records");
        List<OrderRequestDto> orderRequestDtoList = orderService.getAllOrder();
        return ResponseEntity.ok(orderRequestDtoList);
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderRequestDto> getOrderById(@PathVariable Long id){
        //log.info("inside method order controller and finding for id"+id);
        OrderRequestDto orderRequestDto = orderService.getOrderById(id);
        return ResponseEntity.ok(orderRequestDto);
    }

    @PostMapping("/create-order")
    public ResponseEntity<OrderRequestDto> createOrder(@RequestBody OrderRequestDto orderRequestDto){
        OrderRequestDto orderRequestDto1 = orderService.createOrder(orderRequestDto);
        return ResponseEntity.ok(orderRequestDto1);
    }
}
