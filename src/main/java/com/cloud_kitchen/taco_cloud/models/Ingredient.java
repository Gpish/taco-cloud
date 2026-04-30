package com.cloud_kitchen.taco_cloud.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.List;

//@Data           // toString, equalsAndHashCode, getter, setter, requiredArgsConstructor(constructor for final fields)
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PRIVATE, force = true)
@Entity
@Table(name = "ingredients")
public class Ingredient {

    @Id
    private final String id;

    @NotBlank
    private final String name;

    @NotNull
    @Enumerated(EnumType.STRING)
    private final IngredientType type;
}
