package com.sanadfinance.currency_exchange.Integrations;

import com.sanadfinance.currency_exchange.dto.OpenExchangeRatesResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "openExchangeRates")
public interface OpenExchangeRatesClient {

    //current (free) OpenExchangeRates plan does not support changing the base currency
    //so we will always use USD as the base currency
    @GetMapping("/latest.json")
    OpenExchangeRatesResponse getLatestRates(
            @RequestParam("app_id") String appId,
            @RequestParam("symbols") String symbols);
}
