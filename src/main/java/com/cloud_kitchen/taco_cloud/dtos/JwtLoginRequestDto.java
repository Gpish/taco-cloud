package com.cloud_kitchen.taco_cloud.dtos;

import jakarta.validation.constraints.NotBlank;

public record JwtLoginRequestDto(
        @NotBlank String token
) {
}
