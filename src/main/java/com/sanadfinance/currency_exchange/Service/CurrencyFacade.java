package com.sanadfinance.currency_exchange.Service;

import com.sanadfinance.currency_exchange.dto.*;
import org.springframework.data.domain.Page;

import java.util.List;

public interface CurrencyFacade {
    CurrencyDto addCurrency(CurrencyRequestDto dto);
    Page<CurrencyResponseDto> getListOfCurrencies(Integer page, Integer size, CurrencySearchCriteria currencySearchCriteria);
    List<CurrencyExchangeRateDto> getExchangeRates(String code);
}
