package com.ecomerce.ecomerceBacked.service;

import com.ecomerce.ecomerceBacked.model.Order;
import com.ecomerce.ecomerceBacked.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {
    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }
    public Order placeOrder(Order order){
        return orderRepository.save(order);
    }
    public List<Order> getOrders(){
        return  orderRepository.findAll();
    }
}
