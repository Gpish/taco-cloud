package com.cloud_kitchen.taco_cloud.controllers;

import com.cloud_kitchen.taco_cloud.dtos.CreateTacoRequestDto;
import com.cloud_kitchen.taco_cloud.models.Ingredient;
import com.cloud_kitchen.taco_cloud.models.IngredientType;
import com.cloud_kitchen.taco_cloud.models.Order;
import com.cloud_kitchen.taco_cloud.models.Taco;
import com.cloud_kitchen.taco_cloud.repositories.IngredientRepository;
import com.cloud_kitchen.taco_cloud.repositories.TacoRepository;
import com.cloud_kitchen.taco_cloud.services.IDesignService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/design")
@SessionAttributes("order")
public class DesignController {
//    private static int designCallCount = 0;
    private static int modelAttribCallCount = 0;

    @Autowired
    private IngredientRepository ingredientRepository;

    @Autowired
    private IDesignService designService;

    @ModelAttribute   // called every time any request mapping methods are called
    private void addIngredientsToModel(Model model) {
        List<Ingredient> allIngredients = ingredientRepository.findAll();

        for (IngredientType ingredientType : IngredientType.values()) {
            model.addAttribute(
                    ingredientType.toString().toLowerCase(),
                    allIngredients.stream()
                            .filter(ingredient -> ingredient.getType().equals(ingredientType))
                            .collect(Collectors.toList())
            );
        }

    }

    @ModelAttribute(name = "order")
    private Order getOrder(Model model) {
        modelAttribCallCount++;
        model.addAttribute("modelAttribCallCount", modelAttribCallCount);
        return new Order();
    }

    @GetMapping
    public String designForm(Model model) {
        model.addAttribute("taco", new CreateTacoRequestDto());
//        model.addAttribute("taco", new Taco());
//        designCallCount++;
//        model.addAttribute("designCallCount", designCallCount);

        return "design";
    }

    @PostMapping
    public String processDesign(@Valid @ModelAttribute("taco") CreateTacoRequestDto taco,
                                Errors errors,
                                @ModelAttribute("order") Order order) {
        if  (errors.hasErrors()) {
            return "design";
        }

        designService.processDesign(taco, order);

        return "orderConfirmation";
    }
}
