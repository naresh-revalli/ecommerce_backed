package com.ecomerce.ecomerceBacked.controller;

import com.ecomerce.ecomerceBacked.model.Order;
import com.ecomerce.ecomerceBacked.service.OrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("orders")
public class OrderController {
    private  final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }
    @PostMapping
    public Order placeOrder(@RequestBody Order order){
        return orderService.placeOrder(order);
    }
    @GetMapping
    public List<Order> getOrders(){
        return orderService.getOrders();
    }
}
