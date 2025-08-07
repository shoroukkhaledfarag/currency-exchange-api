package com.sanadfinance.currency_exchange.util;

import com.sanadfinance.currency_exchange.dto.CurrencyRequestDto;
import com.sanadfinance.currency_exchange.exceptions.DuplicateCurrencyCodeException;
import com.sanadfinance.currency_exchange.repository.CurrencyRepository;
import io.micrometer.common.util.StringUtils;
import org.springframework.stereotype.Component;

@Component
public class CurrencyValidator {
    private final CurrencyRepository currencyRepository;

    public CurrencyValidator(CurrencyRepository currencyRepository) {
        this.currencyRepository = currencyRepository;
    }

    public void validateCurrencyRequest(CurrencyRequestDto dto) {
        if (dto == null || StringUtils.isBlank(dto.getCode())) {
            throw new IllegalArgumentException("Currency code must not be null or blank.");
        }
        if (currencyRepository.existsByCodeIgnoreCase(dto.getCode())) {
            throw new DuplicateCurrencyCodeException("Currency code already exists.");
        }
    }

}
