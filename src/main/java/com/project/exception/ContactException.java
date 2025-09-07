package com.project.exception;

import lombok.Getter;

@Getter
public class ContactException extends Exception {

    private final ContactErrorCode errorCode;

    public ContactException(ContactErrorCode errorCode) {
        super(errorCode.getMessage());
        this.errorCode = errorCode;
    }

    public ContactException(ContactErrorCode errorCode, Throwable cause) {
        super(errorCode.getMessage(), cause);
        this.errorCode = errorCode;
    }

}
