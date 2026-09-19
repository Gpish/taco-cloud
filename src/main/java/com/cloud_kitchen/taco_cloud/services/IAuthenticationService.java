package com.cloud_kitchen.taco_cloud.services;

import com.cloud_kitchen.taco_cloud.dtos.JwtLoginRequestDto;
import com.cloud_kitchen.taco_cloud.dtos.LoginRequestDto;
import com.cloud_kitchen.taco_cloud.dtos.SignupRequestDto;
import com.cloud_kitchen.taco_cloud.models.User;

public interface IAuthenticationService {

    User processNewUserRegistration(SignupRequestDto signupRequestDto);

    boolean validateLogin(LoginRequestDto loginRequestDto);

    String validateLoginViaJwt(LoginRequestDto loginRequestDto);
}
