package com.sanadfinance.currency_exchange.Service.impl;

import com.sanadfinance.currency_exchange.Service.CurrencyFacade;
import com.sanadfinance.currency_exchange.Service.CurrencyService;
import com.sanadfinance.currency_exchange.Service.ExchangeRateService;
import com.sanadfinance.currency_exchange.dto.*;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CurrencyFacadeImpl implements CurrencyFacade {

     private final CurrencyService currencyService;
     private final ExchangeRateService exchangeRateService;

     public CurrencyFacadeImpl(CurrencyService currencyService, ExchangeRateService exchangeRateService) {
         this.currencyService = currencyService;
         this.exchangeRateService = exchangeRateService;
     }


    @Override
    public CurrencyDto addCurrency(CurrencyRequestDto dto) {
        return currencyService.addCurrency(dto);
    }

    @Override
    public Page<CurrencyResponseDto> getListOfCurrencies(Integer page, Integer size, CurrencySearchCriteria currencySearchCriteria) {
        return currencyService.getListOfCurrencies(page, size, currencySearchCriteria);
    }

    @Override
    public List<CurrencyExchangeRateDto> getExchangeRates(String code) {
        return exchangeRateService.getExchangeRates(code);
    }
}
