package com.sanadfinance.currency_exchange.Service;

import com.sanadfinance.currency_exchange.dto.CurrencyExchangeRateDto;

import java.util.List;
import java.util.Map;

public interface ExchangeRateService {
    Map<String, Double> getLatestRates();
    List<CurrencyExchangeRateDto> getExchangeRates(String code);
}
