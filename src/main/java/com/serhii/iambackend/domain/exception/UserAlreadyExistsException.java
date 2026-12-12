package com.serhii.iambackend.domain.exception;

public class UserAlreadyExistsException
        extends RuntimeException {

    public UserAlreadyExistsException() {
        super("Email already registered");
    }
}