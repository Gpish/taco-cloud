package com.cloud_kitchen.taco_cloud.dtos;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginRequestDto {

    @NotBlank(message = "Invalid username or password")
    private String username;

    @NotBlank
    private String password;
}
