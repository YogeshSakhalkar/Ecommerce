package com.example.inventory_service.controller;

import com.example.inventory_service.client.OrderFeignClient;
import com.example.inventory_service.dto.OrderRequestDto;
import com.example.inventory_service.dto.ProductDto;
import com.example.inventory_service.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;


import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    private final ProductService productService;
    private final DiscoveryClient discoveryClient;
    private final RestClient restClient;
    private final OrderFeignClient orderFeignClient;

    public ProductController(ProductService productService, DiscoveryClient discoveryClient, RestClient restClient, OrderFeignClient orderFeignClient) {
        this.productService = productService;
        this.discoveryClient = discoveryClient;
        this.restClient = restClient;
        this.orderFeignClient = orderFeignClient;
    }

    @GetMapping
    public ResponseEntity<List<ProductDto>> getALlInventory(){
        List<ProductDto> inventories = productService.getAllInventory();
        return  ResponseEntity.ok(inventories);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductDto> getInventoryById(@PathVariable Long id){
        ProductDto inventory = productService.getProductById(id);
        return ResponseEntity.ok(inventory);
    }

    @GetMapping("/fetchOrders")
    public String fetchFromOrderOrderService(){
//        ServiceInstance orderService = discoveryClient.getInstances("order-service")
//                .getFirst();
//        String response = restClient.get()
//                .uri(orderService.getUri()+"/orders/core/helloOrders")
//                .retrieve().body(String.class);
//        return response;

        return orderFeignClient.helloOrder();
    }

    @PutMapping("/reduce-stocks")
    public ResponseEntity<Double> reduceStocks(@RequestBody OrderRequestDto orderRequestDto){
        Double totalprice = productService.reduceStocks(orderRequestDto);
        return ResponseEntity.ok(totalprice);
    }
}
