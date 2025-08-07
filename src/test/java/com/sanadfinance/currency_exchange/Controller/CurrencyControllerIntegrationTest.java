package com.sanadfinance.currency_exchange.Controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sanadfinance.currency_exchange.CurrencyExchangeApplicationTests;
import com.sanadfinance.currency_exchange.dto.CurrencyRequestDto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@AutoConfigureMockMvc
class CurrencyControllerIntegrationTest  extends CurrencyExchangeApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testAddCurrencyEndpoint() throws Exception {
        CurrencyRequestDto requestDto = new CurrencyRequestDto("USD");

        mockMvc.perform(post("/api/v1/currencies")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDto)))
                .andDo(print())
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.code").value("USD"));
    }

    @Test
    void testGetCurrenciesEndpoint() throws Exception {
        mockMvc.perform(get("/api/v1/currencies/0/10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").exists());
    }
}
