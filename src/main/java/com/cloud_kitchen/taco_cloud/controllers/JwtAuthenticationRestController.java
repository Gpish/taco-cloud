package com.cloud_kitchen.taco_cloud.controllers;

import com.cloud_kitchen.taco_cloud.dtos.JwtLoginRequestDto;
import com.cloud_kitchen.taco_cloud.dtos.LoginRequestDto;
import com.cloud_kitchen.taco_cloud.dtos.LoginResponseDto;
import com.cloud_kitchen.taco_cloud.dtos.SignupRequestDto;
import com.cloud_kitchen.taco_cloud.models.User;
import com.cloud_kitchen.taco_cloud.services.IAuthenticationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth/jwt")
public class JwtAuthenticationRestController {

    private final IAuthenticationService authenticationService;

    public JwtAuthenticationRestController(@Qualifier("JwtAuthenticationService") IAuthenticationService authenticationService) {
        this.authenticationService = authenticationService;
    }

    @PostMapping("/signup")
    public ResponseEntity<String> signup(@Valid @RequestBody SignupRequestDto signupRequestDto) {
        return null;
    }


    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@Valid @RequestBody LoginRequestDto loginRequestDto) {
        String token = authenticationService.validateLoginViaJwt(loginRequestDto);

        LoginResponseDto loginResponseDto = new LoginResponseDto();
        loginResponseDto.setToken(token);

        return new ResponseEntity<>(loginResponseDto,  HttpStatus.OK);
    }

    @GetMapping("/who")
    public String greetAuthenticatedUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        System.out.println(authentication.getPrincipal());
        return "Hello " + authentication.getPrincipal() + ", welcome to secured world!";
    }
}
