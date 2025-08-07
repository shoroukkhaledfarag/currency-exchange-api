package com.sanadfinance.currency_exchange.scheduler;

import com.sanadfinance.currency_exchange.Service.ExchangeRateService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class ExchangeRateScheduler {

    private final ExchangeRateService exchangeRateService;

    //Scheduled to run every hour on the hour
    @Scheduled(cron = "0 0 * * * *")
//    @Scheduled(cron = "0 */5 * * * *")
    public void fetchAndPersistExchangeRates() {
        try {
            log.info("Starting scheduled fetch of exchange rates...");
            exchangeRateService.getLatestRates();
            log.info("Exchange rates successfully updated and persisted.");
        } catch (Exception e) {
            log.error("Failed to update exchange rates: {}", e.getMessage(), e);
        }
    }
}
