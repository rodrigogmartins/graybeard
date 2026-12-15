package com.acme.shop.domain.users.list;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.acme.shop.cross.pagination.Ordering;
import com.acme.shop.cross.pagination.PaginatedResponse;
import com.acme.shop.cross.pagination.Pagination;
import com.acme.shop.domain.users.list.exceptions.InvalidListUsersParameterException;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ListUsersService {

    private static final int MAX_LIMIT = 50;
    private static final Map<String, String> ORDER_COLUMNS = Map.of("name", "name", "createdAt", "created_at");

    private final ListUsersRepository listUsersRepository;

    public PaginatedResponse<UsersData> list(int limit, int offset, String orderBy, String orientation) {
        if (limit < 1 || limit > MAX_LIMIT) {
            throw new InvalidListUsersParameterException("INVALID_LIMIT", "limit must be between 1 and 50");
        }
        if (offset < 0) {
            throw new InvalidListUsersParameterException("INVALID_OFFSET", "offset must not be negative");
        }
        String column = ORDER_COLUMNS.get(orderBy);
        if (column == null) {
            throw new InvalidListUsersParameterException("INVALID_ORDER_BY", "orderBy must be name or createdAt");
        }
        if (!orientation.equals("ASC") && !orientation.equals("DESC")) {
            throw new InvalidListUsersParameterException("INVALID_ORIENTATION", "orientation must be ASC or DESC");
        }
        List<UserListItem> users = listUsersRepository.find(limit + 1, offset, column, orientation);
        boolean hasNextPage = users.size() > limit;
        Pagination pagination = new Pagination(limit, offset, hasNextPage, new Ordering(orderBy, orientation));
        return new PaginatedResponse<>(new UsersData(hasNextPage ? users.subList(0, limit) : users), pagination);
    }
}
