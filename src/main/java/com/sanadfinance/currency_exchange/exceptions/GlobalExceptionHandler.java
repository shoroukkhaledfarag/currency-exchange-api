package com.sanadfinance.currency_exchange.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final String ERROR_KEY = "error";
    private static final String MESSAGE_KEY = "message";

    private static final String FAILED_TO_ADD_CURRENCY = "Failed to add currency";
    private static final String DUPLICATE_CODE_ERROR = "Duplicate currency code";
    private static final String VALIDATION_ERROR = "Validation failed";
    private static final String INTERNAL_SERVER_ERROR = "Internal Server Error";
    private static final String INVALID_PAGE_REQUEST = "Invalid page request";

    @ExceptionHandler(InvalidPageRequestException.class)
    public ResponseEntity<Map<String, String>> handleInvalidPageRequestException(InvalidPageRequestException ex) {
        return buildErrorResponse(INVALID_PAGE_REQUEST, ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(CurrencyCreationException.class)
    public ResponseEntity<Map<String, String>> handleCurrencyCreationException(CurrencyCreationException ex) {
        return buildErrorResponse(FAILED_TO_ADD_CURRENCY, ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(DuplicateCurrencyCodeException.class)
    public ResponseEntity<Map<String, String>> handleDuplicateCodeException(DuplicateCurrencyCodeException ex) {
        return buildErrorResponse(DUPLICATE_CODE_ERROR, ex.getMessage(), HttpStatus.CONFLICT);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleIllegalArgumentException(IllegalArgumentException ex) {
        return buildErrorResponse(VALIDATION_ERROR, ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, String>> handleGenericException(Exception ex) {
        return buildErrorResponse(INTERNAL_SERVER_ERROR, ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
    }

    private ResponseEntity<Map<String, String>> buildErrorResponse(String error, String message, HttpStatus status) {
        Map<String, String> response = new HashMap<>();
        response.put(ERROR_KEY, error);
        response.put(MESSAGE_KEY, message);
        return new ResponseEntity<>(response, status);
    }
}
