package com.cloud_kitchen.taco_cloud.services;

import com.cloud_kitchen.taco_cloud.models.Order;
import com.cloud_kitchen.taco_cloud.models.Taco;
import com.cloud_kitchen.taco_cloud.repositories.OrderRepository;
import com.cloud_kitchen.taco_cloud.repositories.TacoRepository;
import org.springframework.stereotype.Service;

@Service
public class DesignService implements IDesignService {

    private final TacoRepository tacoRepository;

    public DesignService(TacoRepository tacoRepository) {
        this.tacoRepository = tacoRepository;
    }

    @Override
    public void processDesign(Taco taco, Order order) {
        Taco newTaco = tacoRepository.save(taco);
        order.getTacos().add(newTaco);
    }
}
