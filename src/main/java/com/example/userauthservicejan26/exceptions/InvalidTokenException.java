package com.example.userauthservicejan26.exceptions;

public class InvalidTokenException extends RuntimeException {
    private String message;

    public InvalidTokenException(String message) {
        super(message);
    }
}
