package com.practice.springtoolcallingpractice.service;

import com.practice.springtoolcallingpractice.entities.Order;
import com.practice.springtoolcallingpractice.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class OrderService {

  private final OrderRepository orderRepository;
  public OrderService(OrderRepository orderRepository) {
    this.orderRepository = orderRepository;
  }

  public UUID createOrder(Order order) {
    return orderRepository.saveAndFlush(order).getId();
  }
  public Order getOrderById(UUID id) {
    return orderRepository.findById(id).orElse(null);
  }
  public void deleteOrderById(UUID id) {
    orderRepository.deleteById(id);
  }
}
