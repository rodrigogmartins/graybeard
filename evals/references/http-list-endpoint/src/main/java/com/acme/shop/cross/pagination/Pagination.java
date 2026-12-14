package com.acme.shop.cross.pagination;

public record Pagination(int limit, int offset, boolean hasNextPage, Ordering ordering) {
}
