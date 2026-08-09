package com.qj.bank.exception;

public class ApiException extends RuntimeException {
    public ApiException(String message) {
        super(message);
    }
}
