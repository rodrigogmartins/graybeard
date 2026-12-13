package com.acme.shop.transport.api.products.pricing;

import java.math.BigDecimal;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.acme.shop.domain.products.pricing.PriceCalculatorService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class PriceController {

    private final PriceCalculatorService priceCalculatorService;

    @GetMapping("/products/{productId}/price")
    public BigDecimal price(@PathVariable long productId,
                            @RequestParam BigDecimal unitPrice,
                            @RequestParam int quantity,
                            @RequestParam(required = false) BigDecimal discountPercent) {
        return priceCalculatorService.calculate(unitPrice, quantity, discountPercent);
    }
}
