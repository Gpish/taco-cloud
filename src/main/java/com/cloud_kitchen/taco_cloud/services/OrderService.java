package com.cloud_kitchen.taco_cloud.services;

import com.cloud_kitchen.taco_cloud.models.Order;
import com.cloud_kitchen.taco_cloud.models.User;
import com.cloud_kitchen.taco_cloud.repositories.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.support.SessionStatus;

@Service
public class OrderService implements IOrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Override
    public void processOrder(Order order, User user, SessionStatus status) {
        order.setUser(user);
        orderRepository.save(order);
        status.setComplete();
    }
}
