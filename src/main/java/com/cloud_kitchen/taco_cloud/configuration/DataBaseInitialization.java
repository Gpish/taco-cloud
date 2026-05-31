package com.cloud_kitchen.taco_cloud.configuration;

import com.cloud_kitchen.taco_cloud.models.Ingredient;
import com.cloud_kitchen.taco_cloud.models.IngredientType;
import com.cloud_kitchen.taco_cloud.models.User;
import com.cloud_kitchen.taco_cloud.repositories.IngredientRepository;
import com.cloud_kitchen.taco_cloud.repositories.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
public class DataBaseInitialization implements CommandLineRunner {

    private final IngredientRepository ingredientRepository;

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    public DataBaseInitialization(IngredientRepository ingredientRepository,
                                  UserRepository userRepository,
                                  PasswordEncoder passwordEncoder) {
        this.ingredientRepository = ingredientRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        if (ingredientRepository.count() == 0) {
            List<Ingredient> allIngredients = Arrays.asList(
                    new Ingredient("FLTO", "Flour Tortilla", IngredientType.WRAP),
                    new Ingredient("COTO", "Corn Tortilla", IngredientType.WRAP),
                    new Ingredient("GRBF", "Ground Beef", IngredientType.PROTEIN),
                    new Ingredient("CARN", "Carnitas", IngredientType.PROTEIN),
                    new Ingredient("TMTO", "Diced Tomatoes", IngredientType.VEGGIE),
                    new Ingredient("LETC", "Lettuce", IngredientType.VEGGIE),
                    new Ingredient("CHED", "Cheddar", IngredientType.CHEESE),
                    new Ingredient("JACK", "Monterrey Jack", IngredientType.CHEESE),
                    new Ingredient("SLSA", "Salsa", IngredientType.SAUCE),
                    new Ingredient("SRCR", "Sour Cream", IngredientType.SAUCE)
            );
            ingredientRepository.saveAll(allIngredients);
        }

        if (userRepository.count() == 0) {
            User ivan = new User();
            ivan.setName("ivan");
            ivan.setEmail("ivan.gupta@gmail.com");
            ivan.setPassword(passwordEncoder.encode("passpass"));

            User ishita = new User();
            ishita.setName("ishita");
            ishita.setEmail("ishita.gupta@gmail.com");
            ishita.setPassword(passwordEncoder.encode("pisspass"));

            List<User> allUsers = Arrays.asList(ivan, ishita);

            userRepository.saveAll(allUsers);
        }
    }
}
