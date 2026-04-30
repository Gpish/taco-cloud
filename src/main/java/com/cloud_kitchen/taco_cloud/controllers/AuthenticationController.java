package com.cloud_kitchen.taco_cloud.controllers;

import com.cloud_kitchen.taco_cloud.dtos.LoginRequestDto;
import com.cloud_kitchen.taco_cloud.dtos.UserSignupRequestDto;
import com.cloud_kitchen.taco_cloud.models.User;
import com.cloud_kitchen.taco_cloud.repositories.UserRepository;
import com.cloud_kitchen.taco_cloud.services.IAuthenticationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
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

    @Autowired
    private final IAuthenticationService authenticationService;

    public AuthenticationController(IAuthenticationService authenticationService) {
        this.authenticationService = authenticationService;
    }

    @GetMapping("/register")
    public String register(Model model) {
        model.addAttribute("userSignupRequestDto", new UserSignupRequestDto());

        return "signup";
    }

    @GetMapping("/login")
    public String login(Model model) {
        model.addAttribute("loginRequestDto", new LoginRequestDto());

        return "login";
    }

    @PostMapping("/register")
    public String processRegistration(@Valid @ModelAttribute("userSignupRequestDto") UserSignupRequestDto userSignupDto,
                                      Errors errors) {
        if (errors.hasErrors()) {
            return "signup";
        }

        authenticationService.processNewUserRegistration(userSignupDto.getUsername(),
                userSignupDto.getEmail(),
                userSignupDto.getPassword());

        return "redirect:/auth/login";
    }

    @PostMapping("/login")
    public String processLoginRequest(@Valid @ModelAttribute(name = "loginDto") LoginRequestDto loginDto, Errors errors) {
        if (errors.hasErrors()) {
            return "login";
        }

        if (authenticationService.validateLogin(loginDto.getUsername(), loginDto.getPassword())) {
            return "design";
        }

        return "login";
    }
}
