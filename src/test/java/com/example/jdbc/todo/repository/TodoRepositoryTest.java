package com.example.jdbc.todo.repository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.JdbcTest;
import org.springframework.context.annotation.Import;
import org.springframework.jdbc.core.JdbcTemplate;

import com.example.jdbc.todo.entity.Todo;

@JdbcTest
@Import(TodoRepository.class)
public class TodoRepositoryTest {

    @Autowired
    private TodoRepository todoRepository;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private Todo todo1;
    private Todo todo2;

    @BeforeEach
    void setUp() {

        jdbcTemplate.execute("DELETE FROM todos");

        todo1 = new Todo();
        todo1.setTitle("Walk the dog");
        todo1.setCompleted(false);
        todoRepository.save(todo1);

        todo2 = new Todo();
        todo2.setTitle("Talk to Priya");
        todo2.setCompleted(false);
        todoRepository.save(todo2);

        // sync IDs back
        List<Todo> todos = todoRepository.findAll();
        todo1.setId(todos.get(0).getId());
        todo2.setId(todos.get(1).getId());
    }

    @Test
    void findAll_ShouldReturnAllTodos() {
        List<Todo> todos = todoRepository.findAll();
        assertEquals(2, todos.size());
    }

    @Test
    void findById_WhenExists_ShouldReturnTodo() {
        Optional<Todo> result = todoRepository.findById(todo1.getId());
        assertTrue(result.isPresent());
        assertEquals("Walk the dog", result.get().getTitle());
    }

    @Test
    void findById_WhenNotExists_ShouldReturnEmpty() {
        Optional<Todo> result = todoRepository.findById(999);
        assertTrue(result.isEmpty());
    }

    @Test
    void save_ShouldInsertNewTodo() {
        Todo newTodo = new Todo();
        newTodo.setTitle("Learn Spring Boot");
        newTodo.setCompleted(false);

        int rows = todoRepository.save(newTodo);
        assertEquals(1, rows);

        List<Todo> todos = todoRepository.findAll();
        assertEquals(3, todos.size());
    }

    @Test
    void update_ShouldModifyExistingTodo() {
        todo1.setTitle("Walk the dog home");
        todo1.setCompleted(true);

        int rows = todoRepository.update(todo1);
        assertEquals(1, rows);

        Todo updatedTodo = todoRepository.findById(todo1.getId()).get();
        assertEquals("Walk the dog home", updatedTodo.getTitle());
        assertTrue(updatedTodo.getCompleted());

    }

    @Test
    void delete_ShouldRemoveTodo() {
        int rows = todoRepository.delete(todo1.getId());
        assertEquals(1, rows);

        assertTrue(todoRepository.findById(todo1.getId()).isEmpty());
    }
}
