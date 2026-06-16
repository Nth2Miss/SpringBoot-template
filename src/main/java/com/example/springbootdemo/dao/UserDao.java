package com.example.springbootdemo.dao;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

@Repository
public class UserDao {
    private static final String TABLE_NAME = "`user`";

    private final JdbcTemplate jdbcTemplate;

    public UserDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Map<String, Object>> findAll() {
        String sql = "select * from " + TABLE_NAME;
        return jdbcTemplate.queryForList(sql);
    }

    public Map<String, Object> findById(Long id) {
        String sql = "select * from " + TABLE_NAME + " where id = ?";
        try {
            return jdbcTemplate.queryForMap(sql, id);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    public int insert(Map<String, Object> user) {
        Map<String, Object> values = removeId(user);

        if (values.isEmpty()) {
            throw new IllegalArgumentException("request body cannot be empty");
        }

        StringJoiner columns = new StringJoiner(", ");
        StringJoiner placeholders = new StringJoiner(", ");
        List<Object> params = new ArrayList<>();

        values.forEach((column, value) -> {
            columns.add(toColumnName(column));
            placeholders.add("?");
            params.add(value);
        });

        String sql = "insert into " + TABLE_NAME + " (" + columns + ") values (" + placeholders + ")";
        return jdbcTemplate.update(sql, params.toArray());
    }

    public int update(Long id, Map<String, Object> user) {
        Map<String, Object> values = removeId(user);

        if (values.isEmpty()) {
            throw new IllegalArgumentException("request body cannot be empty");
        }

        StringJoiner sets = new StringJoiner(", ");
        List<Object> params = new ArrayList<>();

        values.forEach((column, value) -> {
            sets.add(toColumnName(column) + " = ?");
            params.add(value);
        });
        params.add(id);

        String sql = "update " + TABLE_NAME + " set " + sets + " where id = ?";
        return jdbcTemplate.update(sql, params.toArray());
    }

    public int delete(Long id) {
        String sql = "delete from " + TABLE_NAME + " where id = ?";
        return jdbcTemplate.update(sql, id);
    }

    private Map<String, Object> removeId(Map<String, Object> body) {
        if (body == null || body.isEmpty()) {
            return Collections.emptyMap();
        }

        Map<String, Object> values = new LinkedHashMap<>(body);
        values.remove("id");
        return values;
    }

    private String toColumnName(String column) {
        if (!column.matches("[A-Za-z_][A-Za-z0-9_]*")) {
            throw new IllegalArgumentException("invalid column name: " + column);
        }

        return "`" + column + "`";
    }
}
