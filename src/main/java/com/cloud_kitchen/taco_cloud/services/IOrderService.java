package com.cloud_kitchen.taco_cloud.services;

import com.cloud_kitchen.taco_cloud.models.Order;
import com.cloud_kitchen.taco_cloud.models.User;
import org.springframework.web.bind.support.SessionStatus;

public interface IOrderService {
    public void processOrder(Order order, User user, SessionStatus status);
}
