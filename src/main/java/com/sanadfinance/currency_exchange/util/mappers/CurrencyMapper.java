package com.sanadfinance.currency_exchange.util.mappers;

import com.sanadfinance.currency_exchange.dto.CurrencyDto;
import com.sanadfinance.currency_exchange.dto.CurrencyRequestDto;
import com.sanadfinance.currency_exchange.dto.CurrencyResponseDto;
import com.sanadfinance.currency_exchange.entity.Currency;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CurrencyMapper {

    Currency toEntity(CurrencyRequestDto dto);

    CurrencyResponseDto toResponseDto(Currency entity);

    CurrencyDto toCurrencyDto(Currency entity);

    List<CurrencyResponseDto> toCurrencyResponseDtoList(List<Currency> currencies);
}
