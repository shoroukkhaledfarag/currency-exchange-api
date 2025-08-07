package com.sanadfinance.currency_exchange.util.custom_validators.annotations;

import com.sanadfinance.currency_exchange.util.custom_validators.validators.CurrencySearchCriteriaValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = CurrencySearchCriteriaValidator.class)
@Documented
public @interface ValidCurrencySearchCriteria {
    String message() default "Invalid Currency Search Criteria";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
