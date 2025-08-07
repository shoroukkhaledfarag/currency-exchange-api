package com.sanadfinance.currency_exchange.dto;

import com.sanadfinance.currency_exchange.util.custom_validators.annotations.ValidCurrencySearchCriteria;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@ValidCurrencySearchCriteria
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CurrencySearchCriteria {
    @Schema(description = "Search term",defaultValue = "")
    private String search = "";

    @Schema(description = "Sort by field",defaultValue = "code")
    private String sortBy = "code";

    @Schema(description = "Sort order (asc or desc)", defaultValue = "asc")
    private String sortOrder = "asc";
}

