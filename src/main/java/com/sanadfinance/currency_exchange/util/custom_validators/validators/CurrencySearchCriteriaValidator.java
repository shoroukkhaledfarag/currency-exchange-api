package com.sanadfinance.currency_exchange.util.custom_validators.validators;
import com.sanadfinance.currency_exchange.entity.Currency;
import com.sanadfinance.currency_exchange.dto.CurrencySearchCriteria;
import com.sanadfinance.currency_exchange.util.custom_validators.annotations.ValidCurrencySearchCriteria;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.Arrays;

public class CurrencySearchCriteriaValidator implements ConstraintValidator<ValidCurrencySearchCriteria, CurrencySearchCriteria> {

    @Override
    public boolean isValid(CurrencySearchCriteria criteria, ConstraintValidatorContext context) {
        boolean isValid = true;

        if (criteria == null) {
            addViolation(context, "criteria", "Search criteria must not be null");
            return false;
        }

        String sortOrder = criteria.getSortOrder();
        if (sortOrder != null && !sortOrder.equalsIgnoreCase("asc") && !sortOrder.equalsIgnoreCase("desc")) {
            addViolation(context, "sortOrder", "Sort order must be 'asc' or 'desc'");
            isValid = false;
        }

        String sortBy = criteria.getSortBy();
        if (sortBy != null && !isValidField(sortBy)) {
            addViolation(context, "sortBy", "Sort by field '" + sortBy + "' does not exist");
            isValid = false;
        }

        return isValid;
    }

    private boolean isValidField(String fieldName) {
        return Arrays.stream(Currency.class.getDeclaredFields())
                .anyMatch(field -> field.getName().equalsIgnoreCase(fieldName));
    }

    private void addViolation(ConstraintValidatorContext context, String field, String message) {
        context.disableDefaultConstraintViolation();
        context.buildConstraintViolationWithTemplate(message)
                .addPropertyNode(field)
                .addConstraintViolation();
    }
}
