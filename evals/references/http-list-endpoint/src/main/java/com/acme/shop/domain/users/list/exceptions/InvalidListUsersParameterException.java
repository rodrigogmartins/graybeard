package com.acme.shop.domain.users.list.exceptions;

import lombok.Getter;

@Getter
public class InvalidListUsersParameterException extends RuntimeException {

    private final String code;

    public InvalidListUsersParameterException(String code, String message) {
        super(message);
        this.code = code;
    }
}
