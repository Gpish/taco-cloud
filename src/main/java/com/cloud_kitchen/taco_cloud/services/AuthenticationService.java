package com.cloud_kitchen.taco_cloud.services;

import com.cloud_kitchen.taco_cloud.dtos.LoginRequestDto;
import com.cloud_kitchen.taco_cloud.dtos.SignupRequestDto;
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
    public User processNewUserRegistration(SignupRequestDto signupRequestDto) {
        User user = new User();

        user.setEmail(signupRequestDto.getEmail());
        user.setPassword(passwordEncoder.encode(signupRequestDto.getPassword()));

        return userRepository.save(user);
    }

    @Override
    public boolean validateLogin(LoginRequestDto loginRequestDto) {
        String email = loginRequestDto.email();
        String password = loginRequestDto.password();

        User user = userRepository.findByEmail(email).get();

        return passwordEncoder.matches(password, user.getPassword());
    }
}
