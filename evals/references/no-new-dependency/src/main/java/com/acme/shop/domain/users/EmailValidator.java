package com.acme.shop.domain.users;

import java.util.regex.Pattern;

import org.springframework.stereotype.Component;

import com.acme.shop.domain.users.exceptions.InvalidEmailException;

@Component
public class EmailValidator {

    private static final int MAX_LENGTH = 254;
    private static final Pattern FORMAT = Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");

    public void validate(String email) {
        if (email == null || email.length() > MAX_LENGTH || !FORMAT.matcher(email).matches()) {
            throw new InvalidEmailException("Email inválido");
        }
    }
}
