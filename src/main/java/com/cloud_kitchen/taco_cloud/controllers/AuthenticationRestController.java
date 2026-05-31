package com.cloud_kitchen.taco_cloud.controllers;

import com.cloud_kitchen.taco_cloud.dtos.LoginRequestDto;
import com.cloud_kitchen.taco_cloud.dtos.SignupRequestDto;
import com.cloud_kitchen.taco_cloud.models.User;
import com.cloud_kitchen.taco_cloud.services.IAuthenticationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/api/auth")
public class AuthenticationRestController {

    private final IAuthenticationService authenticationService;

    public AuthenticationRestController(IAuthenticationService authenticationService) {
        this.authenticationService = authenticationService;
    }

    @PostMapping("/signup")
    public ResponseEntity<String> signup(@Valid @RequestBody SignupRequestDto signupRequestDto) {

        User user = authenticationService.processNewUserRegistration(signupRequestDto);

        if (user == null) {
            return new ResponseEntity<>("Could not sign up", HttpStatus.BAD_REQUEST);
        }

        return new ResponseEntity<>(
                "User with username = " + user.getUsername() + " created with id = " + user.getId(),
                HttpStatus.CREATED
        );
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@Valid @RequestBody LoginRequestDto loginRequestDto) {
        Boolean authentic = authenticationService.validateLogin(loginRequestDto);

        return new ResponseEntity<>(authentic.toString(), HttpStatus.OK);
    }
}
