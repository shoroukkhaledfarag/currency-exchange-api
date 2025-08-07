package com.sanadfinance.currency_exchange.repository;

import com.sanadfinance.currency_exchange.entity.Currency;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CurrencyRepository extends JpaRepository<Currency, Long> {
    Page<Currency> findByCodeContainingIgnoreCase(String search, Pageable pageable);

    boolean existsByCodeIgnoreCase(String trim);
}
