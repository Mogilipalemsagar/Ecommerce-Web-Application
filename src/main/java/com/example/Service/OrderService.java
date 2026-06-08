package com.example.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Model.Order;
import com.example.Repo.OrderRepo;

import java.util.List;
import java.util.Optional;

@Service
public class OrderService {

    @Autowired
    private OrderRepo orderRepo;

    // ✅ Place Order
    public Order placeOrder(Order order) {
        return orderRepo.save(order);
    }

    // ✅ Get All Orders
    public List<Order> getAllOrders() {
        return orderRepo.findAll();
    }

    // ✅ Get Order by ID
    public Order getOrderById(Long id) {
        Optional<Order> order = orderRepo.findById(id);
        return order.orElseThrow(() -> new RuntimeException("Order not found"));
    }
}