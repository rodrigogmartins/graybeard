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
            throw new InvalidPriceException("Invalid unit price");
        }
        if (quantity < 1 || quantity > MAX_QUANTITY) {
            throw new InvalidPriceException("Quantity must be between 1 and 1000");
        }
        if (discountPercent != null && (discountPercent.signum() < 0 || discountPercent.compareTo(MAX_REQUESTED_DISCOUNT) > 0)) {
            throw new InvalidPriceException("Discount must be between 0 and 100");
        }
        BigDecimal discount = discountPercent == null ? BigDecimal.ZERO : discountPercent.min(MAX_DISCOUNT_PERCENT);
        BigDecimal gross = unitPrice.multiply(BigDecimal.valueOf(quantity));
        BigDecimal factor = BigDecimal.ONE.subtract(discount.movePointLeft(2));
        return gross.multiply(factor).setScale(2, RoundingMode.HALF_EVEN);
    }
}
