package com.cloud_kitchen.taco_cloud.controllers;

import com.cloud_kitchen.taco_cloud.dtos.LoginRequestDto;
import com.cloud_kitchen.taco_cloud.dtos.SignupRequestDto;
import com.cloud_kitchen.taco_cloud.services.IAuthenticationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/auth")
public class AuthenticationController {

    private final IAuthenticationService authenticationService;

    public AuthenticationController(@Qualifier("AuthenticationService") IAuthenticationService authenticationService) {
        this.authenticationService = authenticationService;
    }

    @GetMapping("/register")
    public String register(Model model) {
        model.addAttribute("signupRequestDto", new SignupRequestDto());

        return "signup";
    }

    @GetMapping("/login")
    public String login(Model model) {
        model.addAttribute("loginRequestDto", new LoginRequestDto(null, null));

        return "login";
    }

    @PostMapping("/register")
    public String processRegistration(@Valid @ModelAttribute("signupRequestDto") SignupRequestDto signupRequestDto,
                                      Errors errors) {
        if (errors.hasErrors()) {
            return "signup";
        }

        authenticationService.processNewUserRegistration(signupRequestDto);

        return "redirect:/auth/login";
    }

    @PostMapping("/login")
    public String processLoginRequest(@Valid @ModelAttribute(name = "loginRequestDto") LoginRequestDto loginRequestDto,
                                      Errors errors) {
        if (errors.hasErrors()) {
            return "login";
        }

        if (authenticationService.validateLogin(loginRequestDto)) {
            System.out.println("Checking inside AuthController");
            return "design";
        }

        return "login";
    }
}
