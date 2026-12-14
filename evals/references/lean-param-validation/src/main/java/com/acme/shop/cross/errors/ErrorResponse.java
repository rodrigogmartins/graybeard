package com.acme.shop.cross.errors;

import java.util.List;

public record ErrorResponse(List<ApiError> errors) {

    public static ErrorResponse of(String code, String message) {
        return new ErrorResponse(List.of(new ApiError(code, message)));
    }
}
