package com.example.userauthservicejan26.exceptions;

public class UserNotSignedupException extends RuntimeException {
    public UserNotSignedupException(String message) {
        super(message);
    }
}
