package com.cloud_kitchen.taco_cloud.services;

import com.cloud_kitchen.taco_cloud.dtos.CreateTacoRequestDto;
import com.cloud_kitchen.taco_cloud.exceptions.IngredientNotFoundException;
import com.cloud_kitchen.taco_cloud.exceptions.TacoNotFoundException;
import com.cloud_kitchen.taco_cloud.models.Ingredient;
import com.cloud_kitchen.taco_cloud.models.Order;
import com.cloud_kitchen.taco_cloud.models.Taco;
import com.cloud_kitchen.taco_cloud.repositories.IngredientRepository;
import com.cloud_kitchen.taco_cloud.repositories.TacoRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DesignService implements IDesignService {

    private final TacoRepository tacoRepository;
    private final IngredientRepository ingredientRepository;

    public DesignService(TacoRepository tacoRepository, IngredientRepository ingredientRepository) {
        this.tacoRepository = tacoRepository;
        this.ingredientRepository = ingredientRepository;
    }

    @Override
    public Taco processDesign(CreateTacoRequestDto createTacoRequestDto, Order order) {
        Taco taco = new Taco();

        taco.setName(createTacoRequestDto.getName());

        List<Ingredient> ingredients = new ArrayList<>();
        for (String ingredientId :  createTacoRequestDto.getIngredients()) {
            Ingredient ingredient = ingredientRepository
                    .findById(ingredientId)
                    .orElseThrow(() -> new IngredientNotFoundException("Ingredient with id " + ingredientId + " not found"));
            ingredients.add(ingredient);
        }
        taco.setIngredients(ingredients);

        if (order != null) {
            order.getTacos().add(taco);
        }

        return tacoRepository.save(taco);
    }

    @Override
    public Taco getTacoById(Long id) {
        return tacoRepository
                .findById(id)
                .orElseThrow(() -> new TacoNotFoundException("Taco with id " + id + " not found"));
    }

}
