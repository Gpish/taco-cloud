package com.cloud_kitchen.taco_cloud.services;

import com.cloud_kitchen.taco_cloud.dtos.CreateTacoRequestDto;
import com.cloud_kitchen.taco_cloud.models.Order;
import com.cloud_kitchen.taco_cloud.models.Taco;

public interface IDesignService {
    // order == null ? stateless REST design : stateful MVC design
    Taco processDesign(CreateTacoRequestDto createTacoRequestDto, Order order);

    Taco getTacoById(Long id);
}
