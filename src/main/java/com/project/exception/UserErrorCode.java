package com.project.exception;

import lombok.Getter;

@Getter
public enum UserErrorCode {
    USER_NOT_FOUND("User not found."),
    DUPLICATE_USERNAME("Username already exists."),
    INVALID_PASSWORD("Invalid password."),
    DUPLICATE_EMAIL("Email already exists");

    private final String message;

    UserErrorCode(String message) {
        this.message = message;
    }

}
