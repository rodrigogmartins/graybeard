package com.acme.shop.domain.users.list;

import java.time.Instant;

public record UserListItem(long id, String name, String email, String status, Instant createdAt) {
}
