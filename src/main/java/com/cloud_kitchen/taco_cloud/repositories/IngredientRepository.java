package com.cloud_kitchen.taco_cloud.repositories;

import com.cloud_kitchen.taco_cloud.models.Ingredient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IngredientRepository extends JpaRepository<Ingredient, String> {
}
