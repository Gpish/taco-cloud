package com.cloud_kitchen.taco_cloud.services;

import com.cloud_kitchen.taco_cloud.models.User;

public interface IAuthenticationService {

    public User processNewUserRegistration(String username, String email, String password);

    public boolean validateLogin(String username, String password);
}
