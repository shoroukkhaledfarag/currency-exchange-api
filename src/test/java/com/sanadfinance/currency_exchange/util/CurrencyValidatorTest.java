package com.sanadfinance.currency_exchange.util;

import com.sanadfinance.currency_exchange.dto.CurrencyRequestDto;
import com.sanadfinance.currency_exchange.exceptions.DuplicateCurrencyCodeException;
import com.sanadfinance.currency_exchange.repository.CurrencyRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CurrencyValidatorTest {

    private CurrencyRepository currencyRepository;
    private CurrencyValidator currencyValidator;

    @BeforeEach
    void setUp() {
        currencyRepository = mock(CurrencyRepository.class);
        currencyValidator = new CurrencyValidator(currencyRepository);
    }

    @Test
    void shouldThrowIllegalArgumentExceptionWhenDtoIsNull() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> currencyValidator.validateCurrencyRequest(null)
        );
        assertEquals("Currency code must not be null or blank.", exception.getMessage());
    }

    @Test
    void shouldThrowIllegalArgumentExceptionWhenCodeIsBlank() {
        CurrencyRequestDto dto = new CurrencyRequestDto("   ");

        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> currencyValidator.validateCurrencyRequest(dto)
        );
        assertEquals("Currency code must not be null or blank.", exception.getMessage());
    }

    @Test
    void shouldThrowDuplicateCurrencyCodeExceptionWhenCodeAlreadyExists() {
        String code = "USD";
        when(currencyRepository.existsByCodeIgnoreCase(code)).thenReturn(true);

        CurrencyRequestDto dto = new CurrencyRequestDto(code);

        DuplicateCurrencyCodeException exception = assertThrows(
            DuplicateCurrencyCodeException.class,
            () -> currencyValidator.validateCurrencyRequest(dto)
        );
        assertEquals("Currency code already exists.", exception.getMessage());
    }

    @Test
    void shouldPassValidationWhenCodeIsValidAndNotExists() {
        String code = "EUR";
        when(currencyRepository.existsByCodeIgnoreCase(code)).thenReturn(false);

        CurrencyRequestDto dto = new CurrencyRequestDto(code);

        assertDoesNotThrow(() -> currencyValidator.validateCurrencyRequest(dto));
        verify(currencyRepository).existsByCodeIgnoreCase(code);
    }
}
