package com.sanadfinance.currency_exchange.util.custom_validators;

import com.sanadfinance.currency_exchange.repository.CurrencyRepository;
import com.sanadfinance.currency_exchange.util.custom_validators.validators.CurrencyCodeValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CurrencyCodeValidatorTest {

    private CurrencyRepository currencyRepository;
    private CurrencyCodeValidator validator;
    private ConstraintValidatorContext context;

    @BeforeEach
    void setUp() {
        currencyRepository = mock(CurrencyRepository.class);
        validator = new CurrencyCodeValidator(currencyRepository);
        context = mock(ConstraintValidatorContext.class);
    }

    @Test
    void isValid_shouldReturnFalseWhenCodeIsBlank() {
        assertFalse(validator.isValid("  ", context));
        assertFalse(validator.isValid("", context));
        assertFalse(validator.isValid(null, context));
    }

    @Test
    void isValid_shouldReturnTrueWhenCodeExistsIgnoringCase() {
        when(currencyRepository.existsByCodeIgnoreCase("USD")).thenReturn(true);
        boolean result = validator.isValid(" USD ", context);
        assertTrue(result);
        verify(currencyRepository).existsByCodeIgnoreCase("USD");
    }

    @Test
    void isValid_shouldReturnFalseWhenCodeDoesNotExist() {
        when(currencyRepository.existsByCodeIgnoreCase("XYZ")).thenReturn(false);
        boolean result = validator.isValid("XYZ", context);
        assertFalse(result);
        verify(currencyRepository).existsByCodeIgnoreCase("XYZ");
    }
}
