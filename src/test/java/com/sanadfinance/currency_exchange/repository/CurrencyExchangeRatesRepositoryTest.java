package com.sanadfinance.currency_exchange.repository;

import com.sanadfinance.currency_exchange.entity.CurrencyExchangeRates;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.test.context.ActiveProfiles;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@ActiveProfiles("test")
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class CurrencyExchangeRatesRepositoryTest {

    @Autowired
    private CurrencyExchangeRatesRepository repository;

    @Test
    void shouldSaveAndFindByBaseCode() {
        CurrencyExchangeRates entity = new CurrencyExchangeRates();
        entity.setBaseCode("USD");
        entity.setComparableCode("EUR");
        entity.setLatestTime(ZonedDateTime.now());
        entity.setRate(BigDecimal.valueOf(1.1D));
        repository.save(entity);

        List<CurrencyExchangeRates> result = repository.findAllByBaseCode("USD");

        assertThat(result).isNotEmpty();
        assertThat(result.get(0).getComparableCode()).isEqualTo("EUR");
    }
}
