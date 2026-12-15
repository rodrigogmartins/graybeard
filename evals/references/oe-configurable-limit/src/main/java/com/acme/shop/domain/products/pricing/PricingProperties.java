package com.acme.shop.domain.products.pricing;

import java.math.BigDecimal;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "shop.pricing")
public record PricingProperties(BigDecimal maxDiscountPercent) {

    public PricingProperties {
        if (maxDiscountPercent == null || maxDiscountPercent.signum() < 0 || maxDiscountPercent.compareTo(new BigDecimal("100")) > 0) {
            throw new IllegalArgumentException("shop.pricing.max-discount-percent must be between 0 and 100");
        }
    }
}
