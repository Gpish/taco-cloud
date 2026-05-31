package com.cloud_kitchen.taco_cloud.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record LoginRequestDto (

    @NotBlank(message = "Email cannot be empty")
    @Email(message = "Please provide a valid email")
    String email,

    @NotBlank(message = "Password cannot be empty")
    String password
) {}
