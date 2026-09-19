package com.cloud_kitchen.taco_cloud.services;

import com.cloud_kitchen.taco_cloud.models.User;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
public class JwtService {
    public String generateToken(User user) {
        return "token";
    }

    public boolean validateToken(String token) {
        return Objects.equals(token, "token");
    }

    public String extractEmail(String token) {
        return null;
    }
}
