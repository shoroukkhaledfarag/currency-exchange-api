package com.sanadfinance.currency_exchange.Service;

import com.sanadfinance.currency_exchange.dto.CurrencyDto;
import com.sanadfinance.currency_exchange.dto.CurrencyRequestDto;
import com.sanadfinance.currency_exchange.dto.CurrencyResponseDto;
import com.sanadfinance.currency_exchange.dto.CurrencySearchCriteria;
import org.springframework.data.domain.Page;

public interface CurrencyService {
     CurrencyDto addCurrency(CurrencyRequestDto dto);
     Page<CurrencyResponseDto> getListOfCurrencies(Integer page,Integer size,CurrencySearchCriteria currencySearchCriteria);
}
