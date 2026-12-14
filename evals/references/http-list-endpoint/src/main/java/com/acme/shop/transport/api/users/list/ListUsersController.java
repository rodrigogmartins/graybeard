package com.acme.shop.transport.api.users.list;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import com.acme.shop.cross.errors.ErrorResponse;
import com.acme.shop.cross.pagination.PaginatedResponse;
import com.acme.shop.domain.users.list.ListUsersService;
import com.acme.shop.domain.users.list.UsersData;
import com.acme.shop.domain.users.list.exceptions.InvalidListUsersParameterException;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class ListUsersController {

    private final ListUsersService listUsersService;

    @GetMapping("/users")
    public PaginatedResponse<UsersData> list(@RequestParam(defaultValue = "10") int limit,
                                             @RequestParam(defaultValue = "0") int offset,
                                             @RequestParam(defaultValue = "name") String orderBy,
                                             @RequestParam(defaultValue = "ASC") String orientation) {
        return listUsersService.list(limit, offset, orderBy, orientation);
    }

    @ExceptionHandler(InvalidListUsersParameterException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handle(InvalidListUsersParameterException exception) {
        return ErrorResponse.of(exception.getCode(), exception.getMessage());
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handle(MethodArgumentTypeMismatchException exception) {
        return ErrorResponse.of("INVALID_PARAMETER", exception.getName() + " deve ser numérico");
    }
}
