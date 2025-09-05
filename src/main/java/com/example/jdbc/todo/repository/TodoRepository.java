package com.example.jdbc.todo.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.example.jdbc.todo.entity.Todo;

@Repository
public class TodoRepository {

    private final JdbcTemplate jdbcTemplate;

    public TodoRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Todo> rowMapper = (rs, rowNum) -> {
        Todo todo = new Todo();
        todo.setId(rs.getInt("id"));
        todo.setTitle(rs.getString("title"));
        todo.setCompleted(rs.getBoolean("completed"));
        return todo;
    };

    private static final String GET_ALL_TODOS = """
                SELECT * FROM todos
            """;

    private static final String GET_TODO_BY_ID = """
                SELECT * FROM todos WHERE id = ?
            """;

    private static final String SAVE_TODO = """
                INSERT INTO todos (title, completed) VALUES (?, ?)
            """;

    private static final String UPDATE_TODO = """
                UPDATE todos SET title = ?, completed = ? WHERE id = ?
            """;

    private static final String DELETE_TODO = """
                DELETE FROM todos WHERE id = ?
            """;

    public List<Todo> findAll() {
        return jdbcTemplate.query(GET_ALL_TODOS, rowMapper);
    }

    public Optional<Todo> findById(Integer id) {
        try {
            return Optional.ofNullable(
                    jdbcTemplate.queryForObject(GET_TODO_BY_ID, rowMapper, id));
        } catch (EmptyResultDataAccessException e) {
            return Optional.empty();
        }
    }

    public int save(Todo todo) {
        return jdbcTemplate.update(
                SAVE_TODO,
                todo.getTitle(), todo.getCompleted());
    }

    public int update(Todo todo) {
        return jdbcTemplate.update(
                UPDATE_TODO,
                todo.getTitle(), todo.getCompleted(), todo.getId());
    }

    public int delete(int id) {
        return jdbcTemplate.update(DELETE_TODO, id);
    }
}
