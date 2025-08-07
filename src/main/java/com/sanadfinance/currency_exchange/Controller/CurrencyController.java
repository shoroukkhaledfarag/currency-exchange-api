package com.sanadfinance.currency_exchange.Controller;

import com.sanadfinance.currency_exchange.Service.CurrencyFacade;
import com.sanadfinance.currency_exchange.dto.*;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Validated
@RestController
@RequestMapping("/api/v1/currencies")
public class CurrencyController {

    private final CurrencyFacade currencyFacade;

    public CurrencyController(CurrencyFacade currencyFacade) {
        this.currencyFacade = currencyFacade;
    }


    @Operation(summary = "Add a new currency",
            description = "Creates and saves a new currency based on request data")
    @PostMapping
    public ResponseEntity<CurrencyDto> addCurrency(@Valid @RequestBody CurrencyRequestDto request) {
        CurrencyDto savedDto = currencyFacade.addCurrency(request);
        return new ResponseEntity<>(savedDto, HttpStatus.CREATED);
    }

    @Operation(summary = "Paginated List of currencies",
            description = "Retrieves paginated list of currencies")
    @GetMapping("/{page}/{size}")
    public ResponseEntity<Page<CurrencyResponseDto>> getListOfCurrencies(
            @PathVariable(name = "page", required = false) @Min(0) Integer page,
            @PathVariable(name = "size", required = false) @Min(1) Integer size,
            @RequestParam(name="search", required = false, defaultValue = "") String search,
            @RequestParam(name = "sortBy", required = false, defaultValue = "code") String sortBy,
            @RequestParam(name = "sortOrder", defaultValue = "asc")
            @Pattern(regexp = "asc|desc", flags = Pattern.Flag.CASE_INSENSITIVE) String sortOrder
    ) {
        CurrencySearchCriteria criteria = new CurrencySearchCriteria(search, sortBy, sortOrder);
        Page<CurrencyResponseDto> pageResult = currencyFacade.getListOfCurrencies(page, size,criteria);
        return ResponseEntity.ok(pageResult);
    }

    @GetMapping("/{code}/exchange-rates")
    public ResponseEntity<List<CurrencyExchangeRateDto>> getExchangeRates(@PathVariable String code) {
        List<CurrencyExchangeRateDto> exchangeRates = currencyFacade.getExchangeRates(code);
        return ResponseEntity.ok(exchangeRates);
    }

}
