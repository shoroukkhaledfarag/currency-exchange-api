package com.sanadfinance.currency_exchange.dto;

import lombok.*;

import java.time.ZonedDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CurrencyExchangeRateDto {
    private Long id;
    private String baseCode;
    private String comparableCode;
    private Double rate;
    private ZonedDateTime latestTime;
}
