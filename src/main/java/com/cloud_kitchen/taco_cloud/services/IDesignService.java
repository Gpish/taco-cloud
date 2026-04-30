package com.cloud_kitchen.taco_cloud.services;

import com.cloud_kitchen.taco_cloud.models.Order;
import com.cloud_kitchen.taco_cloud.models.Taco;

public interface IDesignService {
    public void processDesign(Taco taco, Order order);
}
