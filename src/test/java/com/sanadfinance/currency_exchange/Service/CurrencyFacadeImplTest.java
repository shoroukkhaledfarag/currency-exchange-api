package com.sanadfinance.currency_exchange.Service;

import com.sanadfinance.currency_exchange.Service.impl.CurrencyFacadeImpl;
import com.sanadfinance.currency_exchange.dto.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.data.domain.*;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CurrencyFacadeImplTest {

    @Mock
    private CurrencyService currencyService;

    @Mock
    private ExchangeRateService exchangeRateService;

    @InjectMocks
    private CurrencyFacadeImpl currencyFacade;

    private CurrencyRequestDto requestDto;
    private CurrencyDto currencyDto;
    private CurrencySearchCriteria criteria;
    private CurrencyResponseDto responseDto;
    private Page<CurrencyResponseDto> responsePage;
    private List<CurrencyExchangeRateDto> exchangeRates;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        requestDto = new CurrencyRequestDto("USD");
        currencyDto = new CurrencyDto(1L, "USD");
        criteria = new CurrencySearchCriteria("usd", "code", "asc");
        responseDto = new CurrencyResponseDto(1L, "USD");
        responsePage = new PageImpl<>(List.of(responseDto));
        CurrencyExchangeRateDto dto = new CurrencyExchangeRateDto();
        dto.setBaseCode("USD");
        dto.setComparableCode("EGP");
        dto.setRate(15.5);
        exchangeRates = List.of(dto);
    }

    @Test
    void addCurrency_shouldDelegateToService() {
        when(currencyService.addCurrency(requestDto)).thenReturn(currencyDto);

        CurrencyDto result = currencyFacade.addCurrency(requestDto);

        assertEquals(currencyDto, result);
        verify(currencyService).addCurrency(requestDto);
    }

    @Test
    void getListOfCurrencies_shouldDelegateToService() {
        when(currencyService.getListOfCurrencies(0, 10, criteria)).thenReturn(responsePage);

        Page<CurrencyResponseDto> result = currencyFacade.getListOfCurrencies(0, 10, criteria);

        assertEquals(responsePage, result);
        verify(currencyService).getListOfCurrencies(0, 10, criteria);
    }

    @Test
    void getExchangeRates_shouldDelegateToService() {
        when(exchangeRateService.getExchangeRates("USD")).thenReturn(exchangeRates);

        List<CurrencyExchangeRateDto> result = currencyFacade.getExchangeRates("USD");

        assertEquals(exchangeRates, result);
        verify(exchangeRateService).getExchangeRates("USD");
    }
}
