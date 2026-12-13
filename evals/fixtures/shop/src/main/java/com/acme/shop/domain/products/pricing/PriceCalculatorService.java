package com.acme.shop.domain.products.pricing;

import java.math.BigDecimal;
import java.math.RoundingMode;

import org.springframework.stereotype.Service;

@Service
public class PriceCalculatorService {

    private static final BigDecimal MAX_DISCOUNT_PERCENT = new BigDecimal("50");

    public BigDecimal calculate(BigDecimal unitPrice, int quantity, BigDecimal discountPercent) {
        if (unitPrice == null || unitPrice.signum() < 0) {
            throw new InvalidPriceException("Preço unitário inválido");
        }
        if (quantity <= 0) {
            throw new InvalidPriceException("Quantidade deve ser maior que zero");
        }
        BigDecimal discount = discountPercent == null ? BigDecimal.ZERO : discountPercent.min(MAX_DISCOUNT_PERCENT);
        BigDecimal gross = unitPrice.multiply(BigDecimal.valueOf(quantity));
        BigDecimal factor = BigDecimal.ONE.subtract(discount.movePointLeft(2));
        return gross.multiply(factor).setScale(2, RoundingMode.HALF_EVEN);
    }
}
