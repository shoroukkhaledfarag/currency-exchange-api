package com.sanadfinance.currency_exchange.Service.impl;

import com.sanadfinance.currency_exchange.Integrations.OpenExchangeRatesClient;
import com.sanadfinance.currency_exchange.Service.ExchangeRateService;
import com.sanadfinance.currency_exchange.dto.CurrencyExchangeRateDto;
import com.sanadfinance.currency_exchange.dto.CurrencyResponseDto;
import com.sanadfinance.currency_exchange.dto.OpenExchangeRatesResponse;
import com.sanadfinance.currency_exchange.entity.Currency;
import com.sanadfinance.currency_exchange.entity.CurrencyExchangeRates;
import com.sanadfinance.currency_exchange.repository.CurrencyExchangeRatesRepository;
import com.sanadfinance.currency_exchange.repository.CurrencyRepository;
import com.sanadfinance.currency_exchange.util.mappers.CurrencyExchangeRatesMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Slf4j
@Service
public class ExchangeRateServiceImpl implements ExchangeRateService {

    private final OpenExchangeRatesClient feignClient;
    private final CurrencyExchangeRatesRepository currencyExchangeRatesRepository;
    private final CurrencyExchangeRatesMapper currencyExchangeRatesMapper;
    private final CurrencyRepository currencyRepository;

    private final Map<String, CurrencyExchangeRateDto> exchangeRateCache = new ConcurrentHashMap<>();

    @Value("${openexchangerates.app-id}")
    private String appId;

    public ExchangeRateServiceImpl(OpenExchangeRatesClient feignClient, CurrencyExchangeRatesRepository currencyExchangeRatesRepository, CurrencyExchangeRatesMapper currencyExchangeRatesMapper, CurrencyRepository currencyRepository) {
        this.feignClient = feignClient;
        this.currencyExchangeRatesRepository = currencyExchangeRatesRepository;
        this.currencyExchangeRatesMapper = currencyExchangeRatesMapper;
        this.currencyRepository = currencyRepository;
    }

    @Override
    public Map<String, Double> getLatestRates() {
        List<String> validCurrencyCodes = currencyRepository.findAll()
                .stream()
                .map(Currency::getCode)
                .toList();
        if (validCurrencyCodes.isEmpty()) {
            throw new IllegalStateException("No valid currency codes available");
        }
        OpenExchangeRatesResponse response = fetchRatesFromApi(validCurrencyCodes);
        persistRates(response);
        return response.getRates();
    }

    @Override
    public List<CurrencyExchangeRateDto> getExchangeRates(String code) {
        CurrencyExchangeRateDto dto = exchangeRateCache.get(code);

        if (dto != null) {
            log.info("Fetched {} from in-memory cache", code);
            return List.of(dto);
        }

        CurrencyExchangeRates latest = currencyExchangeRatesRepository.findTopByComparableCodeOrderByLatestTimeDesc(code);
        if (latest != null) {
            log.warn("Cache miss for {}, fallback to DB", code);
            return List.of(currencyExchangeRatesMapper.toDto(latest));
        }

        log.warn("No exchange rate found for code: {}", code);
        return List.of();
    }


    private OpenExchangeRatesResponse fetchRatesFromApi(List<String> validCurrencyCodes) {
        try {
            String symbolsParam = String.join(",", validCurrencyCodes);
            OpenExchangeRatesResponse response = feignClient.getLatestRates(appId,symbolsParam);
            if (response == null || response.getRates() == null || response.getRates().isEmpty()) {
                throw new IllegalStateException("Empty or null response from exchange rates API");
            }
            return response;
        } catch (Exception e) {
            log.error("Error fetching exchange rates from OpenExchangeRates: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to fetch exchange rates", e);
        }
    }

    private void persistRates(OpenExchangeRatesResponse response) {
        List<String> validCurrencyCodes = currencyRepository.findAll()
                .stream()
                .map(Currency::getCode)
                .toList();

        if (validCurrencyCodes.isEmpty()) {
            log.warn("No valid currency codes found in database. Skipping persistence.");
            return;
        }

        Map<String, Double> filteredRates = response.getRates().entrySet().stream()
                .filter(entry -> validCurrencyCodes.contains(entry.getKey()))
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));

        List<CurrencyExchangeRates> rates = filteredRates.entrySet().stream()
                .map(entry -> {
                    CurrencyExchangeRates rate = new CurrencyExchangeRates();
                    rate.setBaseCode("USD"); // Always USD in free plan
                    rate.setComparableCode(entry.getKey());
                    rate.setRate(BigDecimal.valueOf(entry.getValue()));
                    rate.setLatestTime(
                            Instant.ofEpochSecond(response.getTimestamp())
                                    .atZone(ZoneId.of("UTC"))
                    );
                    return rate;
                })
                .toList();

        // Save if non-empty
        if (!rates.isEmpty()) {
            currencyExchangeRatesRepository.saveAll(rates);
            log.info("Saved {} filtered currency exchange rates to the database.", rates.size());

            // Update in-memory cache
            for (CurrencyExchangeRates rate : rates) {
                CurrencyExchangeRateDto dto = currencyExchangeRatesMapper.toDto(rate);
                exchangeRateCache.put(rate.getComparableCode(), dto);
            }

            log.info("Updated in-memory cache with latest exchange rates.");
        }

    }



}
