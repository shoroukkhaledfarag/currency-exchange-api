package com.sanadfinance.currency_exchange.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

import java.math.BigDecimal;
import java.time.ZonedDateTime;

@Data
@Entity
@Table(name = "currencies_exchange_rates")
public class CurrencyExchangeRates {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "code")
    @Pattern(regexp = "^[A-Z]{3}$", message = "Currency code must be 3 uppercase letters")
    @NotBlank(message = "Currency code is required")
    private String baseCode;

    @NotNull
    @Column(name = "comparable_code")
    @Pattern(regexp = "^[A-Z]{3}$", message = "Currency code must be 3 uppercase letters")
    private String comparableCode;

    @Column(precision = 19, scale = 6, nullable = false)
    private BigDecimal rate;

    @Column(name = "latest_time")
    private ZonedDateTime latestTime;

    @PrePersist
    protected void onCreate() {
        this.latestTime = ZonedDateTime.now();
    }
}
