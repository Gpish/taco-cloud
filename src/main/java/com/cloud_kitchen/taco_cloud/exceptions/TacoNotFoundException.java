package com.cloud_kitchen.taco_cloud.exceptions;

public class TacoNotFoundException extends RuntimeException {
    public TacoNotFoundException(String message) {
        super(message);
    }
}
