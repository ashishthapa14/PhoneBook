package com.project.exception;

import lombok.Getter;

@Getter
public enum ContactErrorCode {
    CONTACT_NOT_FOUND("Contact not found."),
    DUPLICATE_CONTACT("Contact with this name already exists."),
    INVALID_PHONE_NUMBER("Invalid phone number format.");

    private final String message;

    ContactErrorCode(String message) {
        this.message = message;
    }

}
