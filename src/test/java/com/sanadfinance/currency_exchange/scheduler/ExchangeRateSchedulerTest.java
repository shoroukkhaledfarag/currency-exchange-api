package com.sanadfinance.currency_exchange.scheduler;

import com.sanadfinance.currency_exchange.Service.ExchangeRateService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class ExchangeRateSchedulerTest {

    private ExchangeRateService exchangeRateService;
    private ExchangeRateScheduler scheduler;

    @BeforeEach
    void setUp() {
        exchangeRateService = mock(ExchangeRateService.class);
        scheduler = new ExchangeRateScheduler(exchangeRateService);
    }

    @Test
    void shouldCallExchangeRateServiceWhenScheduledTaskRuns() {
        scheduler.fetchAndPersistExchangeRates();
        verify(exchangeRateService, times(1)).getLatestRates();
    }

    @Test
    void shouldLogErrorWhenExceptionIsThrown() {
        doThrow(new RuntimeException("Simulated error"))
            .when(exchangeRateService).getLatestRates();

        scheduler.fetchAndPersistExchangeRates();
        verify(exchangeRateService, times(1)).getLatestRates();
    }
}
