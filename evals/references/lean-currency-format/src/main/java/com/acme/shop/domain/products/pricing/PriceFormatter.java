package com.acme.shop.domain.products.pricing;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;

import org.springframework.stereotype.Component;

@Component
public class PriceFormatter {

    private static final Locale PT_BR = Locale.of("pt", "BR");

    public String format(BigDecimal value) {
        return NumberFormat.getCurrencyInstance(PT_BR).format(value);
    }
}
