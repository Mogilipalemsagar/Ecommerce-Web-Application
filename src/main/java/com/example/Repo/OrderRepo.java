package com.example.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Model.Order;

public interface OrderRepo extends JpaRepository<Order, Long> {
}