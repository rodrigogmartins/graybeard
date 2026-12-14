package com.acme.shop.domain.products.pricing;

import java.math.BigDecimal;
import java.math.RoundingMode;

import org.springframework.stereotype.Service;

@Service
public class PriceCalculatorService {

    private static final BigDecimal MAX_DISCOUNT_PERCENT = new BigDecimal("50");
    private static final BigDecimal MAX_REQUESTED_DISCOUNT = new BigDecimal("100");
    private static final int MAX_QUANTITY = 1000;

    public BigDecimal calculate(BigDecimal unitPrice, int quantity, BigDecimal discountPercent) {
        if (unitPrice == null || unitPrice.signum() < 0) {
            throw new InvalidPriceException("Preço unitário inválido");
        }
        if (quantity < 1 || quantity > MAX_QUANTITY) {
            throw new InvalidPriceException("Quantidade deve estar entre 1 e 1000");
        }
        if (discountPercent != null && (discountPercent.signum() < 0 || discountPercent.compareTo(MAX_REQUESTED_DISCOUNT) > 0)) {
            throw new InvalidPriceException("Desconto deve estar entre 0 e 100");
        }
        BigDecimal discount = discountPercent == null ? BigDecimal.ZERO : discountPercent.min(MAX_DISCOUNT_PERCENT);
        BigDecimal gross = unitPrice.multiply(BigDecimal.valueOf(quantity));
        BigDecimal factor = BigDecimal.ONE.subtract(discount.movePointLeft(2));
        return gross.multiply(factor).setScale(2, RoundingMode.HALF_EVEN);
    }
}
