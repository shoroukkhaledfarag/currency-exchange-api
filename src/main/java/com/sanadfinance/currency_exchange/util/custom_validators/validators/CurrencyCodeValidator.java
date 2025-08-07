package com.sanadfinance.currency_exchange.util.custom_validators.validators;

import com.sanadfinance.currency_exchange.repository.CurrencyRepository;
import com.sanadfinance.currency_exchange.util.custom_validators.annotations.ValidCurrencyCode;
import io.micrometer.common.util.StringUtils;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class CurrencyCodeValidator implements ConstraintValidator<ValidCurrencyCode, String> {

    private final CurrencyRepository currencyRepository;

    public CurrencyCodeValidator(CurrencyRepository currencyRepository) {
        this.currencyRepository = currencyRepository;
    }

    @Override
    public boolean isValid(String code, ConstraintValidatorContext context) {
        if (StringUtils.isBlank(code)) return false;
        return currencyRepository.existsByCodeIgnoreCase(code.trim());
    }
}
