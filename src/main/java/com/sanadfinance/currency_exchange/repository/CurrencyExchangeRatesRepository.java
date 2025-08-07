package com.sanadfinance.currency_exchange.repository;


import com.sanadfinance.currency_exchange.entity.CurrencyExchangeRates;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface CurrencyExchangeRatesRepository extends JpaRepository<CurrencyExchangeRates, Long> {
    List<CurrencyExchangeRates> findAllByBaseCode(String baseCode);
    List<CurrencyExchangeRates> findAllByComparableCode(String code);
    CurrencyExchangeRates findTopByComparableCodeOrderByLatestTimeDesc(String code);
}
