package com.sanadfinance.currency_exchange.util.mappers;

import com.sanadfinance.currency_exchange.dto.CurrencyExchangeRateDto;
import com.sanadfinance.currency_exchange.dto.OpenExchangeRatesResponse;
import com.sanadfinance.currency_exchange.entity.CurrencyExchangeRates;
import org.mapstruct.Mapper;
import org.mapstruct.Named;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Mapper(componentModel = "spring")
public interface CurrencyExchangeRatesMapper {

    CurrencyExchangeRates toEntity(CurrencyExchangeRateDto dto);

    CurrencyExchangeRateDto toDto(CurrencyExchangeRates entity);


    List<CurrencyExchangeRates> toEntityList(List<CurrencyExchangeRateDto> dtos);

    List<CurrencyExchangeRateDto> toDtoList(List<CurrencyExchangeRates> entities);

    @Named("toEntityListFromResponse")
    default List<CurrencyExchangeRates> toEntityList(OpenExchangeRatesResponse response) {
        if (response == null || response.getRates() == null) return new ArrayList<>();

        List<CurrencyExchangeRates> result = new ArrayList<>();
        String baseCode = response.getBase();
        ZonedDateTime latestTime = ZonedDateTime.ofInstant(Instant.ofEpochSecond(response.getTimestamp()), ZoneId.systemDefault());

        for (Map.Entry<String, Double> entry : response.getRates().entrySet()) {
            if (entry.getValue() != null && entry.getValue() > 0) {
                CurrencyExchangeRates rate = new CurrencyExchangeRates();
                rate.setBaseCode(baseCode);
                rate.setComparableCode(entry.getKey());
                rate.setRate(BigDecimal.valueOf(entry.getValue()));
                rate.setLatestTime(latestTime);
                result.add(rate);
            }
        }

        return result;
    }
}
