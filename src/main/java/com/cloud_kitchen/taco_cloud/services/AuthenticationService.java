package com.cloud_kitchen.taco_cloud.services;

import com.cloud_kitchen.taco_cloud.models.User;
import com.cloud_kitchen.taco_cloud.repositories.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthenticationService implements IAuthenticationService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    public AuthenticationService(UserRepository userRepository,
                                 PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public User processNewUserRegistration(String username, String email, String password) {
        return userRepository.save(new User(null,
                username,
                email,
                passwordEncoder.encode(password))
        );
    }

    @Override
    public boolean validateLogin(String username, String password) {
        User user = userRepository.findByUsername(username).get();

        return user.getPassword().equals(passwordEncoder.encode(password));
    }
}
