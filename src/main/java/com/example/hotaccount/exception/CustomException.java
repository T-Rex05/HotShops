package com.example.hotaccount.exception;

public class CustomException extends RuntimeException {
    public CustomException(String format) {
        super(format);
    }
} 