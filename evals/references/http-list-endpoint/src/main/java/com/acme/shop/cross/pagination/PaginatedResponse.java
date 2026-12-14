package com.acme.shop.cross.pagination;

public record PaginatedResponse<T>(T data, Pagination pagination) {
}
