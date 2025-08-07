package com.sanadfinance.currency_exchange.Controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sanadfinance.currency_exchange.Service.CurrencyFacade;
import com.sanadfinance.currency_exchange.dto.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.ZonedDateTime;
import java.util.List;

import static org.mockito.ArgumentMatchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CurrencyController.class)
public class CurrencyControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CurrencyFacade currencyFacade;

    @Autowired
    private ObjectMapper objectMapper;

    private CurrencyRequestDto requestDto;
    private CurrencyDto responseDto;
    private CurrencyResponseDto currencyResponseDto;
    private CurrencyExchangeRateDto exchangeRateDto;

    @BeforeEach
    void setUp() {
        requestDto = new CurrencyRequestDto("USD");
        responseDto = new CurrencyDto(1L, "USD");
        currencyResponseDto = new CurrencyResponseDto(1L, "USD");
        exchangeRateDto = new CurrencyExchangeRateDto(1L,"USD", "EGP", 30.0, ZonedDateTime.parse("2025-08-07T12:00:00Z"));
    }

    @Test
    void addCurrency_shouldReturnCreatedCurrency() throws Exception {
        Mockito.when(currencyFacade.addCurrency(any(CurrencyRequestDto.class))).thenReturn(responseDto);

        mockMvc.perform(post("/api/v1/currencies")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.code").value("USD"));
    }

    @Test
    void getListOfCurrencies_shouldReturnPageOfCurrencies() throws Exception {
        Page<CurrencyResponseDto> mockPage = new PageImpl<>(List.of(currencyResponseDto), PageRequest.of(0, 10), 1);

        Mockito.when(currencyFacade.getListOfCurrencies(anyInt(), anyInt(), any(CurrencySearchCriteria.class)))
                .thenReturn(mockPage);

        mockMvc.perform(get("/api/v1/currencies/0/10")
                        .param("search", "US")
                        .param("sortBy", "code")
                        .param("sortOrder", "asc"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].id").value(1L))
                .andExpect(jsonPath("$.content[0].code").value("USD"));
    }

    @Test
    void getExchangeRates_shouldReturnListOfExchangeRates() throws Exception {
        List<CurrencyExchangeRateDto> rates = List.of(exchangeRateDto);

        Mockito.when(currencyFacade.getExchangeRates("USD")).thenReturn(rates);

        mockMvc.perform(get("/api/v1/currencies/USD/exchange-rates"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].baseCode").value("USD"))
                .andExpect(jsonPath("$[0].comparableCode").value("EGP"))
                .andExpect(jsonPath("$[0].rate").value(30.0));
    }
}
