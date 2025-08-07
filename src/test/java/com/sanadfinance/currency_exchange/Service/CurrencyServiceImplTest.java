package com.sanadfinance.currency_exchange.Service;

import com.sanadfinance.currency_exchange.Service.impl.CurrencyServiceImpl;
import com.sanadfinance.currency_exchange.dto.*;
import com.sanadfinance.currency_exchange.entity.Currency;
import com.sanadfinance.currency_exchange.exceptions.CurrencyCreationException;
import com.sanadfinance.currency_exchange.exceptions.InvalidPageRequestException;
import com.sanadfinance.currency_exchange.repository.CurrencyRepository;
import com.sanadfinance.currency_exchange.util.CurrencyValidator;
import com.sanadfinance.currency_exchange.util.mappers.CurrencyMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.*;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class CurrencyServiceImplTest {

    @Mock
    private CurrencyRepository currencyRepository;

    @Mock
    private CurrencyMapper currencyMapper;

    @Mock
    private CurrencyValidator currencyValidator;

    @InjectMocks
    private CurrencyServiceImpl currencyService;

    private final String VALID_CODE = "USD";
    private CurrencyRequestDto requestDto;
    private Currency entity;
    private Currency savedEntity;
    private CurrencyDto expectedDto;
    private CurrencyResponseDto responseDto;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        requestDto = new CurrencyRequestDto(VALID_CODE);
        entity = new Currency();
        savedEntity = new Currency();
        expectedDto = new CurrencyDto();
        responseDto = new CurrencyResponseDto(1L, VALID_CODE);
    }

    @Test
    void addCurrency_shouldReturnDto_whenValidInput() {
        when(currencyMapper.toEntity(requestDto)).thenReturn(entity);
        when(currencyRepository.save(entity)).thenReturn(savedEntity);
        when(currencyMapper.toCurrencyDto(savedEntity)).thenReturn(expectedDto);

        CurrencyDto result = currencyService.addCurrency(requestDto);

        assertEquals(expectedDto, result);
        verify(currencyValidator).validateCurrencyRequest(requestDto);
        verify(currencyRepository).save(entity);
    }

    @Test
    void addCurrency_shouldThrowCurrencyCreationException_onDataIntegrityViolation() {
        when(currencyMapper.toEntity(requestDto)).thenReturn(entity);
        when(currencyRepository.save(entity)).thenThrow(new DataIntegrityViolationException("Duplicate"));

        assertThrows(CurrencyCreationException.class, () -> currencyService.addCurrency(requestDto));
    }

    @Test
    void addCurrency_shouldThrowCurrencyCreationException_onGeneralException() {
        when(currencyMapper.toEntity(requestDto)).thenReturn(entity);
        when(currencyRepository.save(entity)).thenThrow(new RuntimeException("Unknown"));

        assertThrows(CurrencyCreationException.class, () -> currencyService.addCurrency(requestDto));
    }

    @Test
    void getListOfCurrencies_shouldReturnPage_whenValidRequest() {
        CurrencySearchCriteria criteria = new CurrencySearchCriteria(VALID_CODE, "code", "asc");
        Pageable pageable = PageRequest.of(0, 10, Sort.by(Sort.Direction.ASC, "code"));
        Page<Currency> page = new PageImpl<>(List.of(entity), pageable, 1);

        when(currencyRepository.findByCodeContainingIgnoreCase(VALID_CODE, pageable)).thenReturn(page);
        when(currencyMapper.toResponseDto(entity)).thenReturn(responseDto);

        Page<CurrencyResponseDto> result = currencyService.getListOfCurrencies(0, 10, criteria);

        assertEquals(1, result.getTotalElements());
        assertEquals(responseDto, result.getContent().get(0));
    }

    @Test
    void getListOfCurrencies_shouldThrowException_whenPageExceedsTotal() {
        CurrencySearchCriteria criteria = new CurrencySearchCriteria(VALID_CODE, "code", "asc");
        Page<Currency> page = new PageImpl<>(List.of(), PageRequest.of(5, 10), 2);

        when(currencyRepository.findByCodeContainingIgnoreCase(anyString(), any())).thenReturn(page);

        assertThrows(InvalidPageRequestException.class, () -> {
            currencyService.getListOfCurrencies(5, 10, criteria);
        });
    }

    @Test
    void getListOfCurrencies_shouldUseDefaults_whenPageAndSizeNull() {
        CurrencySearchCriteria criteria = new CurrencySearchCriteria(VALID_CODE, "code", "desc");
        Pageable pageable = PageRequest.of(0, 10, Sort.by(Sort.Direction.DESC, "code"));
        Page<Currency> page = new PageImpl<>(List.of(entity), pageable, 1);

        when(currencyRepository.findByCodeContainingIgnoreCase(VALID_CODE, pageable)).thenReturn(page);
        when(currencyMapper.toResponseDto(entity)).thenReturn(responseDto);

        Page<CurrencyResponseDto> result = currencyService.getListOfCurrencies(null, null, criteria);

        assertEquals(1, result.getTotalElements());
        assertEquals(responseDto, result.getContent().get(0));
    }
}
