package com.sanadfinance.currency_exchange.util.mapper;

import com.sanadfinance.currency_exchange.dto.OpenExchangeRatesResponse;
import com.sanadfinance.currency_exchange.entity.CurrencyExchangeRates;
import com.sanadfinance.currency_exchange.util.mappers.CurrencyExchangeRatesMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class CurrencyExchangeRatesMapperTest {

    @Autowired
    private CurrencyExchangeRatesMapper mapper;

    @Test
    void toEntityListFromResponse_shouldReturnMappedEntities() {
        OpenExchangeRatesResponse response = new OpenExchangeRatesResponse();
        response.setBase("USD");
        response.setTimestamp(1620000000L); // Fixed timestamp
        response.setRates(Map.of("EUR", 0.84, "GBP", 0.72, "INVALID", -1.0, "ZERO", 0.0));

        List<CurrencyExchangeRates> result = mapper.toEntityList(response);

        assertThat(result).hasSize(2);

        CurrencyExchangeRates eur = result.stream().filter(r -> r.getComparableCode().equals("EUR")).findFirst().orElse(null);
        assertThat(eur).isNotNull();
        assertThat(eur.getBaseCode()).isEqualTo("USD");
        assertThat(eur.getRate()).isEqualTo(BigDecimal.valueOf(0.84));
        assertThat(eur.getLatestTime()).isEqualTo(ZonedDateTime.ofInstant(Instant.ofEpochSecond(1620000000L), ZoneId.systemDefault()));

        CurrencyExchangeRates gbp = result.stream().filter(r -> r.getComparableCode().equals("GBP")).findFirst().orElse(null);
        assertThat(gbp).isNotNull();
        assertThat(gbp.getRate()).isEqualTo(BigDecimal.valueOf(0.72));

    }

    @Test
    void toEntityListFromResponse_shouldReturnEmptyListWhenResponseIsNull() {
        List<CurrencyExchangeRates> result = mapper.toEntityList(new ArrayList<>());
        assertThat(result).isEmpty();
    }

    @Test
    void toEntityListFromResponse_shouldReturnEmptyListWhenRatesAreNull() {
        OpenExchangeRatesResponse response = new OpenExchangeRatesResponse();
        response.setRates(null);
        List<CurrencyExchangeRates> result = mapper.toEntityList(response);
        assertThat(result).isEmpty();
    }
}
