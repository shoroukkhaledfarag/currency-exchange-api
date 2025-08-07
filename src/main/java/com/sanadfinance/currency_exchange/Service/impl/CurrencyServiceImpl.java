package com.sanadfinance.currency_exchange.Service.impl;

import com.sanadfinance.currency_exchange.Service.CurrencyService;
import com.sanadfinance.currency_exchange.dto.CurrencyDto;
import com.sanadfinance.currency_exchange.dto.CurrencyRequestDto;
import com.sanadfinance.currency_exchange.dto.CurrencyResponseDto;
import com.sanadfinance.currency_exchange.dto.CurrencySearchCriteria;
import com.sanadfinance.currency_exchange.entity.Currency;
import com.sanadfinance.currency_exchange.exceptions.CurrencyCreationException;
import com.sanadfinance.currency_exchange.exceptions.InvalidPageRequestException;
import com.sanadfinance.currency_exchange.repository.CurrencyRepository;
import com.sanadfinance.currency_exchange.util.CurrencyValidator;
import com.sanadfinance.currency_exchange.util.mappers.CurrencyMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.Map;

@Slf4j
@Service
public class CurrencyServiceImpl implements CurrencyService {

    private final CurrencyRepository currencyRepository;
    private final CurrencyMapper currencyMapper;
    private final CurrencyValidator currencyValidator;

    public CurrencyServiceImpl(
            CurrencyRepository currencyRepository,
            CurrencyMapper currencyMapper,
            CurrencyValidator currencyValidator) {
        this.currencyRepository = currencyRepository;
        this.currencyMapper = currencyMapper;
        this.currencyValidator = currencyValidator;
    }

    @Override
    public CurrencyDto addCurrency(CurrencyRequestDto dto) {
        currencyValidator.validateCurrencyRequest(dto);
        try {
            Currency currencyEntity = currencyMapper.toEntity(dto);
            Currency savedEntity = currencyRepository.save(currencyEntity);
            return currencyMapper.toCurrencyDto(savedEntity);
        } catch (DataIntegrityViolationException ex) {
            log.error("Data integrity violation while saving currency", ex);
            throw new CurrencyCreationException("Currency already exists or invalid data", ex);
        } catch (Exception ex) {
            log.error("Unexpected error while creating currency", ex);
            throw new CurrencyCreationException("Failed to create currency", ex);
        }
    }

    @Override
    public Page<CurrencyResponseDto> getListOfCurrencies(Integer page,Integer size,CurrencySearchCriteria criteria) {
        int safePage = page != null ? page : 0;
        int safeSize = size != null ? size : 10;
        Sort.Direction direction = criteria.getSortOrder().equalsIgnoreCase("desc")
                ? Sort.Direction.DESC : Sort.Direction.ASC;

        Pageable pageable = PageRequest.of(safePage,safeSize, Sort.by(direction, criteria.getSortBy()));
        Page<Currency> resultPage = currencyRepository.findByCodeContainingIgnoreCase(criteria.getSearch(), pageable);

        if (safePage >= resultPage.getTotalPages() && resultPage.getTotalPages() > 0) {
            throw new InvalidPageRequestException("Requested page exceeds total pages (" + resultPage.getTotalPages() + ")");
        }

        return resultPage.map(currencyMapper::toResponseDto);
    }
}
