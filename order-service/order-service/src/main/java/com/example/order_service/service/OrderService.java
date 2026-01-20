package com.example.order_service.service;

import com.example.order_service.client.InventoryOpenFeignClient;
import com.example.order_service.dto.OrderRequestDto;
import com.example.order_service.entities.Order;
import com.example.order_service.entities.OrderItem;
import com.example.order_service.entities.enums.OrderStatus;
import com.example.order_service.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {

    private OrderRepository orderRepository;
    private ModelMapper modelMapper;
    private final InventoryOpenFeignClient inventoryOpenFeignClient;

    public  OrderRequestDto createOrder(OrderRequestDto orderRequestDto) {
        Double totalPrice = inventoryOpenFeignClient.reduceStocks(orderRequestDto);

        Order order = modelMapper.map(orderRequestDto, Order.class);
        for(OrderItem orderItem: order.getOrderItems()){
            orderItem.setOrder(order);
        }
        order.setTotalPrice(totalPrice);
        order.setOrderStatus(OrderStatus.CONFIRMED);

        Order savedOrder = orderRepository.save(order);
        return modelMapper.map(savedOrder, OrderRequestDto.class);
    }

    public List<OrderRequestDto> getAllOrder(){
        //log.info("fetching all records");
        List<Order> orderList = orderRepository.findAll();
        return orderList.stream()
                .map(order -> modelMapper.map(order, OrderRequestDto.class))
                .toList();
    }

    public OrderRequestDto getOrderById(Long id){
       // log.info("fetching records by id"+id);
        Order order = orderRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("order not found"));
        return modelMapper.map(order, OrderRequestDto.class);
    }
}
