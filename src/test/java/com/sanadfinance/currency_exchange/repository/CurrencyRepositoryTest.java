package com.sanadfinance.currency_exchange.repository;

import com.sanadfinance.currency_exchange.entity.Currency;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class CurrencyRepositoryTest {

    @Autowired
    private CurrencyRepository currencyRepository;

    @BeforeEach
    void setUp() {
        currencyRepository.save(new Currency(null, "USD"));
        currencyRepository.save(new Currency(null, "EUR"));
        currencyRepository.save(new Currency(null, "EGP"));
    }

    @Test
    void testExistsByCodeIgnoreCase() {
        boolean existsUsd = currencyRepository.existsByCodeIgnoreCase("usd");
        boolean existsEur = currencyRepository.existsByCodeIgnoreCase("EUR");
        boolean existsInr = currencyRepository.existsByCodeIgnoreCase("INR");

        assertThat(existsUsd).isTrue();
        assertThat(existsEur).isTrue();
        assertThat(existsInr).isFalse();
    }

    @Test
    void testFindByCodeContainingIgnoreCase() {
        Page<Currency> page = currencyRepository.findByCodeContainingIgnoreCase("e", PageRequest.of(0, 10));
        assertThat(page.getContent()).hasSize(2);
    }
}
