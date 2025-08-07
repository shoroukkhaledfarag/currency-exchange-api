package com.sanadfinance.currency_exchange.Service;

import com.sanadfinance.currency_exchange.Integrations.OpenExchangeRatesClient;
import com.sanadfinance.currency_exchange.Service.impl.ExchangeRateServiceImpl;
import com.sanadfinance.currency_exchange.dto.CurrencyExchangeRateDto;
import com.sanadfinance.currency_exchange.dto.OpenExchangeRatesResponse;
import com.sanadfinance.currency_exchange.entity.Currency;
import com.sanadfinance.currency_exchange.entity.CurrencyExchangeRates;
import com.sanadfinance.currency_exchange.repository.CurrencyExchangeRatesRepository;
import com.sanadfinance.currency_exchange.repository.CurrencyRepository;
import com.sanadfinance.currency_exchange.util.mappers.CurrencyExchangeRatesMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.test.util.ReflectionTestUtils;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.ZoneId;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class ExchangeRateServiceImplTest {

    @Mock
    private OpenExchangeRatesClient feignClient;

    @Mock
    private CurrencyExchangeRatesRepository ratesRepo;

    @Mock
    private CurrencyExchangeRatesMapper ratesMapper;

    @Mock
    private CurrencyRepository currencyRepo;

    @InjectMocks
    private ExchangeRateServiceImpl service;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
        ReflectionTestUtils.setField(service, "appId", "dummy-app-id");
    }


    @Test
    void getLatestRates_ShouldFetchFromApiAndPersist() {
        // Arrange
        Currency egpCurrency = new Currency();
        egpCurrency.setId(1L);
        egpCurrency.setCode("EGP");

        List<Currency> currencyList = List.of(egpCurrency);

        when(currencyRepo.findAll()).thenReturn(currencyList);

        OpenExchangeRatesResponse response = new OpenExchangeRatesResponse();
        response.setTimestamp(System.currentTimeMillis() / 1000);
        response.setRates(Map.of("EGP", 15.7));

        when(feignClient.getLatestRates(anyString(), anyString())).thenReturn(response);

        CurrencyExchangeRates exchangeRateEntity = new CurrencyExchangeRates();
        exchangeRateEntity.setBaseCode("USD");
        exchangeRateEntity.setComparableCode("EGP");
        exchangeRateEntity.setRate(BigDecimal.valueOf(15.7));
        exchangeRateEntity.setLatestTime(Instant.ofEpochSecond(response.getTimestamp()).atZone(ZoneId.of("UTC")));

        CurrencyExchangeRateDto dto = new CurrencyExchangeRateDto();
        dto.setBaseCode("USD");
        dto.setComparableCode("EGP");
        dto.setRate(15.7);
        dto.setLatestTime(exchangeRateEntity.getLatestTime());

        // The mapper must return a DTO
        when(ratesMapper.toDto(any())).thenReturn(dto);

        // Act
        Map<String, Double> result = service.getLatestRates();

        // Assert
        assertEquals(1, result.size());
        assertEquals(15.7, result.get("EGP"));
        verify(currencyRepo, never()).saveAll(anyList());
    }


    @Test
    void getLatestRates_ShouldThrowException_WhenNoCurrencies() {
        when(currencyRepo.findAll()).thenReturn(Collections.emptyList());

        Exception exception = assertThrows(IllegalStateException.class, () -> {
            service.getLatestRates();
        });

        assertEquals("No valid currency codes available", exception.getMessage());
    }

    @Test
    void getExchangeRates_ShouldReturnFromCache() {
        CurrencyExchangeRateDto dto = new CurrencyExchangeRateDto();
        dto.setComparableCode("EGP");

        // manually put in cache
        service.getExchangeRates("EGP"); // not needed for setup but ok

        // inject directly
        ReflectionTestUtils.setField(service, "exchangeRateCache", new HashMap<>(Map.of("EGP", dto)));

        List<CurrencyExchangeRateDto> result = service.getExchangeRates("EGP");

        assertEquals(1, result.size());
        assertEquals("EGP", result.get(0).getComparableCode());
    }

    @Test
    void getExchangeRates_ShouldFallbackToDbIfCacheMiss() {
        CurrencyExchangeRates rates = new CurrencyExchangeRates();
        rates.setComparableCode("EGP");

        when(ratesRepo.findTopByComparableCodeOrderByLatestTimeDesc("EGP")).thenReturn(rates);

        CurrencyExchangeRateDto dto = new CurrencyExchangeRateDto();
        dto.setComparableCode("EGP");

        when(ratesMapper.toDto(rates)).thenReturn(dto);

        List<CurrencyExchangeRateDto> result = service.getExchangeRates("EGP");

        assertEquals(1, result.size());
        verify(ratesMapper).toDto(rates);
    }

    @Test
    void getExchangeRates_ShouldReturnEmpty_WhenNotInCacheOrDb() {
        when(ratesRepo.findTopByComparableCodeOrderByLatestTimeDesc("EGP")).thenReturn(null);

        List<CurrencyExchangeRateDto> result = service.getExchangeRates("EGP");

        assertTrue(result.isEmpty());
    }
}
