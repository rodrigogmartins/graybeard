package com.acme.shop.domain.users;

import java.time.Instant;

public record User(long id, String name, String email, String status, Instant createdAt, Instant deletedAt) {
}
