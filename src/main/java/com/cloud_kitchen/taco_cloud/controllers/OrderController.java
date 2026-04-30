package com.cloud_kitchen.taco_cloud.controllers;

import com.cloud_kitchen.taco_cloud.models.Order;
import com.cloud_kitchen.taco_cloud.models.Taco;
import com.cloud_kitchen.taco_cloud.models.User;
import com.cloud_kitchen.taco_cloud.repositories.OrderRepository;
import com.cloud_kitchen.taco_cloud.repositories.TacoRepository;
import com.cloud_kitchen.taco_cloud.services.IOrderService;
import com.cloud_kitchen.taco_cloud.services.OrderService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

@Controller
@RequestMapping("/order")
@SessionAttributes("order")
public class OrderController {

    private final IOrderService orderService;

    public OrderController(IOrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/current")
    public String orderForm(Model model) {
        return "order";
    }

    @PostMapping
    public String processOrder(@ModelAttribute("order") Order order,
                               Errors errors,
                               @AuthenticationPrincipal User user,
                               SessionStatus status) {
        if(errors.hasErrors()) {
            return "order";
        }

        orderService.processOrder(order, user, status);

        return "redirect:/";
    }
}
