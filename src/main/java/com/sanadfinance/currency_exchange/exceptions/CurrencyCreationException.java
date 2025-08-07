package com.sanadfinance.currency_exchange.exceptions;

public class CurrencyCreationException extends RuntimeException {
    public CurrencyCreationException(String message) {
        super(message);
    }

    public CurrencyCreationException(String message, Throwable cause) {
        super(message, cause);
    }
}
