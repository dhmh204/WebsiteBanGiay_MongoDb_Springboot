package com.example.demo.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Order;
import com.example.demo.repository.OrderRepository;

import java.util.List;
import java.util.Date;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "*")
public class OrderController {

    @Autowired
    private OrderRepository orderRepo;

    // Tạo đơn hàng mới (Checkout)
    @PostMapping
    public Order createOrder(@RequestBody Order order) {
        order.setNgayOrder(new Date());
        order.setTrangThai("PENDING"); // Mới đặt hàng
        return orderRepo.save(order);
    }

    // Xem lịch sử đơn hàng của 1 user
    @GetMapping("/user/{userId}")
    public List<Order> getOrderByUser(@PathVariable String userId) {
        return orderRepo.findByUserId(userId);
    }
    
    // Admin: Xem tất cả đơn hàng
    @GetMapping
    public List<Order> getAllOrders() {
        return orderRepo.findAll();
    }
}