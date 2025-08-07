package com.sanadfinance.currency_exchange.exceptions;

public class DuplicateCurrencyCodeException extends RuntimeException {
    public DuplicateCurrencyCodeException(String message) {
        super(message);
    }

    public DuplicateCurrencyCodeException(String message, Throwable cause) {
        super(message, cause);
    }
}