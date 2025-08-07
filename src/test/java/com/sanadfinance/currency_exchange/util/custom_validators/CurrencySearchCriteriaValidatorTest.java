package com.sanadfinance.currency_exchange.util.custom_validators;

import com.sanadfinance.currency_exchange.dto.CurrencySearchCriteria;
import com.sanadfinance.currency_exchange.util.custom_validators.validators.CurrencySearchCriteriaValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CurrencySearchCriteriaValidatorTest {

    private CurrencySearchCriteriaValidator validator;
    private ConstraintValidatorContext context;

    @BeforeEach
    void setUp() {
        validator = new CurrencySearchCriteriaValidator();
        context = mock(ConstraintValidatorContext.class);

        ConstraintValidatorContext.ConstraintViolationBuilder builder = mock(ConstraintValidatorContext.ConstraintViolationBuilder.class);
        ConstraintValidatorContext.ConstraintViolationBuilder.NodeBuilderCustomizableContext nodeBuilder =
                mock(ConstraintValidatorContext.ConstraintViolationBuilder.NodeBuilderCustomizableContext.class);

        when(context.buildConstraintViolationWithTemplate(anyString())).thenReturn(builder);
        when(builder.addPropertyNode(anyString())).thenReturn(nodeBuilder);
    }

    @Test
    void shouldReturnFalse_whenCriteriaIsNull() {
        boolean result = validator.isValid(null, context);
        assertFalse(result);
    }

    @Test
    void shouldReturnTrue_whenSortOrderAndSortByAreValid() {
        CurrencySearchCriteria criteria = new CurrencySearchCriteria();
        criteria.setSortBy("code"); // assuming "code" is a valid field in Currency.class
        criteria.setSortOrder("asc");

        boolean result = validator.isValid(criteria, context);
        assertTrue(result);
    }

    @Test
    void shouldReturnTrue_whenSortOrderAndSortByAreNull() {
        CurrencySearchCriteria criteria = new CurrencySearchCriteria();
        criteria.setSortBy(null);
        criteria.setSortOrder(null);

        boolean result = validator.isValid(criteria, context);
        assertTrue(result);
    }

    @Test
    void shouldReturnFalse_whenSortOrderIsInvalid() {
        CurrencySearchCriteria criteria = new CurrencySearchCriteria();
        criteria.setSortOrder("ascending");

        boolean result = validator.isValid(criteria, context);
        assertFalse(result);
    }

    @Test
    void shouldReturnFalse_whenSortByIsInvalid() {
        CurrencySearchCriteria criteria = new CurrencySearchCriteria();
        criteria.setSortBy("nonExistentField");

        boolean result = validator.isValid(criteria, context);
        assertFalse(result);
    }

    @Test
    void shouldReturnFalse_whenBothSortByAndSortOrderAreInvalid() {
        CurrencySearchCriteria criteria = new CurrencySearchCriteria();
        criteria.setSortBy("xyz");
        criteria.setSortOrder("up");

        boolean result = validator.isValid(criteria, context);
        assertFalse(result);
    }
}
