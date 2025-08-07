package com.sanadfinance.currency_exchange.util.mapper;

import com.sanadfinance.currency_exchange.dto.CurrencyDto;
import com.sanadfinance.currency_exchange.dto.CurrencyRequestDto;
import com.sanadfinance.currency_exchange.dto.CurrencyResponseDto;
import com.sanadfinance.currency_exchange.entity.Currency;
import com.sanadfinance.currency_exchange.util.mappers.CurrencyMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class CurrencyMapperTest {

    @Autowired
    private CurrencyMapper mapper;

    @Test
    void shouldMapCurrencyRequestDtoToEntity() {
        CurrencyRequestDto dto = new CurrencyRequestDto("USD");

        Currency entity = mapper.toEntity(dto);

        assertNotNull(entity, "Mapped entity should not be null");
        assertEquals("USD", entity.getCode(), "Currency code should match");
    }

    @Test
    void shouldMapEntityToCurrencyResponseDto() {
        Currency entity = new Currency();
        entity.setId(1L);
        entity.setCode("EUR");

        CurrencyResponseDto responseDto = mapper.toResponseDto(entity);

        assertNotNull(responseDto, "Mapped DTO should not be null");
        assertEquals(1L, responseDto.getId(), "ID should match");
        assertEquals("EUR", responseDto.getCode(), "Code should match");
    }

    @Test
    void shouldMapEntityToCurrencyDto() {
        Currency entity = new Currency();
        entity.setId(2L);
        entity.setCode("EGP");

        CurrencyDto dto = mapper.toCurrencyDto(entity);

        assertNotNull(dto, "Mapped DTO should not be null");
        assertEquals(2L, dto.getId(), "ID should match");
        assertEquals("EGP", dto.getCode(), "Code should match");
    }

    @Test
    void shouldMapEntityListToCurrencyResponseDtoList() {
        Currency c1 = new Currency();
        c1.setId(1L);
        c1.setCode("USD");

        Currency c2 = new Currency();
        c2.setId(2L);
        c2.setCode("EUR");

        List<CurrencyResponseDto> dtoList = mapper.toCurrencyResponseDtoList(List.of(c1, c2));

        assertNotNull(dtoList, "List should not be null");
        assertEquals(2, dtoList.size(), "Size should match");

        CurrencyResponseDto first = dtoList.get(0);
        CurrencyResponseDto second = dtoList.get(1);

        assertEquals("USD", first.getCode(), "First code should match");
        assertEquals("EUR", second.getCode(), "Second code should match");
    }
}
