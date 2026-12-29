package com.shopsphere.product.annotations;

import com.shopsphere.common.entity.Money;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PriceValidator implements ConstraintValidator<ValidPrice, Money> {

    @Override
    public boolean isValid(Money price, ConstraintValidatorContext context) {
        return price == null || price.paise() > 0;
    }
}
