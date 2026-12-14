package com.acme.shop.domain.users.list;

import java.util.List;
import java.util.Map;

import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import com.acme.shop.domain.users.User;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class ListUsersRepository {

    private final NamedParameterJdbcTemplate jdbc;

    public List<User> find(int limit, int offset, String column, String orientation) {
        String sql = """
            SELECT id, name, email, status, created_at, deleted_at
            FROM users
            WHERE deleted_at IS NULL
            ORDER BY %s %s, id %s
            LIMIT :limit OFFSET :offset
            """.formatted(column, orientation, orientation);
        return jdbc.query(sql, Map.of("limit", limit, "offset", offset), (rs, row) -> new User(
            rs.getLong("id"),
            rs.getString("name"),
            rs.getString("email"),
            rs.getString("status"),
            rs.getTimestamp("created_at").toInstant(),
            null));
    }
}
