package com.sanadfinance.currency_exchange.exceptions;

public class InvalidPageRequestException extends RuntimeException {
    public InvalidPageRequestException(String message) {
        super(message);
    }

    public InvalidPageRequestException(String message, Throwable cause) {
        super(message, cause);
    }
}