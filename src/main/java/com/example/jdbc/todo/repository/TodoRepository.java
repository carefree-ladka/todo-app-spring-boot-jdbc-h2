package com.example.jdbc.todo.repository;

import com.example.jdbc.todo.entity.Todo;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

import static com.example.jdbc.todo.constants.SQLConstants.*;

@Repository
public class TodoRepository {

    private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    public TodoRepository(NamedParameterJdbcTemplate namedParameterJdbcTemplate) {
        this.namedParameterJdbcTemplate = namedParameterJdbcTemplate;
    }

    private final RowMapper<Todo> rowMapper = (rs, rowNum) -> {
        Todo todo = new Todo();
        todo.setId(rs.getInt("id"));
        todo.setTitle(rs.getString("title"));
        todo.setCompleted(rs.getBoolean("completed"));
        return todo;
    };

    public List<Todo> findAll() {
        return namedParameterJdbcTemplate.query(GET_ALL_TODOS, rowMapper);
    }

    public Optional<Todo> findById(Integer id) {
        MapSqlParameterSource params = new MapSqlParameterSource("id", id);
        try {
            return Optional.ofNullable(
                    namedParameterJdbcTemplate.queryForObject(GET_TODO_BY_ID, params, rowMapper));
        } catch (EmptyResultDataAccessException e) {
            return Optional.empty();
        }
    }

    public int save(Todo todo) {
        MapSqlParameterSource params = new MapSqlParameterSource();
        params.addValue("title", todo.getTitle());
        params.addValue("completed", todo.getCompleted());

        return namedParameterJdbcTemplate.update(SAVE_TODO, params);
    }

    public int update(Todo todo) {
        MapSqlParameterSource params = new MapSqlParameterSource();
        params.addValue("id", todo.getId());
        params.addValue("title", todo.getTitle());
        params.addValue("completed", todo.getCompleted());

        return namedParameterJdbcTemplate.update(UPDATE_TODO, params);
    }

    public int delete(int id) {
        MapSqlParameterSource params = new MapSqlParameterSource("id", id);
        return namedParameterJdbcTemplate.update(DELETE_TODO, params);
    }
}
