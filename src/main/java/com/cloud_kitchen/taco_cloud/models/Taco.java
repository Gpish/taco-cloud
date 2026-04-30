package com.cloud_kitchen.taco_cloud.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "tacos")
public class Taco {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @NotNull(message = "Please give your Taco a name")
    @Size(min = 2, max = 100, message = "Name must be 4 to 100 characters long")
    private String name;

    @Size(min = 1, message = "You must at least choose the kind of wrap!")
    @ManyToMany
    @JoinTable(
            name = "tacos_ingredients",
            joinColumns = @JoinColumn(name = "taco_id", referencedColumnName = "id"),
            inverseJoinColumns = @JoinColumn(name = "ingredient_id", referencedColumnName = "id")
    )
    private List<Ingredient> ingredients;
}
