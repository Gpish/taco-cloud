package com.cloud_kitchen.taco_cloud.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserSignupRequestDto {

    @NotBlank(message = "Please provide an username")
    private String username;

    @NotBlank
    @Size(min = 8, message = "Password must be at least 8 characters long")
    private String password;

    @Email(message = "Please provide a valid email")
    private String email;

//    @NotBlank(message = "Street is required")
//    private String street;
//
//    @NotBlank(message = "City is required")
//    private String city;
//
//    @NotBlank(message = "State is required")
//    private String state;
//
//    @NotBlank(message = "Zip code is required")
//    private String zip;

//    @NotBlank(message = "Phone number is required")
//    private String phoneNumber;

//    @CreditCardNumber(message = "Please provide a valid credit card number")
//    private String ccNumber;

//    @Pattern(regexp = "^(0[1-9]|1[0-2])(/)([1-9][0-9])$",
//            message = "Must be formatted MM/YY")
//    private String ccExpiration;

//    @Digits(integer = 3, fraction = 0, message = "Invalid CVV")
//    private String ccCVV;

}
