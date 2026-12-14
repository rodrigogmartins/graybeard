package com.acme.shop.transport.api.products.pricing;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.acme.shop.cross.errors.ErrorResponse;
import com.acme.shop.domain.products.pricing.InvalidPriceException;

@RestControllerAdvice(assignableTypes = PriceController.class)
public class PriceExceptionHandler {

    @ExceptionHandler(InvalidPriceException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handle(InvalidPriceException exception) {
        return ErrorResponse.of("INVALID_PRICE_PARAMETERS", exception.getMessage());
    }
}
