package com.example.jdbc.todo.service;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.jdbc.todo.dto.TodoDTO;
import com.example.jdbc.todo.entity.Todo;
import com.example.jdbc.todo.mapper.TodoMapper;
import com.example.jdbc.todo.repository.TodoRepository;

@ExtendWith(MockitoExtension.class)
public class TodoServiceImplTest {

    @Mock
    private TodoRepository todoRepository;

    @Mock
    private TodoMapper todoMapper;

    @InjectMocks
    private TodoServiceImpl todoService;

    private Todo todo;
    private TodoDTO todoDTO;

    @BeforeEach
    void setUp() {
        todo = new Todo();
        todo.setId(1);
        todo.setTitle("Walk the dog home");
        todo.setCompleted(false);

        todoDTO = new TodoDTO();
        todoDTO.setId(1);
        todoDTO.setTitle("Walk the dog home");
        todoDTO.setCompleted(false);
    }

    @Test
    void getAllTodos_WhenCalled_ShouldReturnAllTodos() {
        when(todoRepository.findAll()).thenReturn(List.of(todo));
        when(todoMapper.toDTO(todo)).thenReturn(todoDTO);

        List<TodoDTO> result = todoService.getAllTodos();

        assertEquals(1, result.size());
        assertEquals("Walk the dog home", result.get(0).getTitle());
    }

    @Test
    void getTodoById_WhenExists_ShouldReturnMappedDTO() {
        when(todoRepository.findById(1)).thenReturn(Optional.of(todo));
        when(todoMapper.toDTO(todo)).thenReturn(todoDTO);

        TodoDTO result = todoService.getTodoById(1);
        assertNotNull(result);
        assertEquals("Walk the dog home", result.getTitle());
    }

    @Test
    void getTodoById_WhenNotExists_ShouldThrowException() {
        when(todoRepository.findById(1)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> todoService.getTodoById(1));

        assertTrue(exception.getMessage().contains("Todo not found with id 1"));
    }

    @Test
    void createTodo_ShouldSaveAndReturnMappedDTO() {
        when(todoMapper.toEntity(todoDTO)).thenReturn(todo);
        when(todoMapper.toDTO(todo)).thenReturn(todoDTO);
        when(todoRepository.save(todo)).thenReturn(1); // save returns rows affected

        TodoDTO result = todoService.createTodo(todoDTO);

        assertEquals("Walk the dog home", result.getTitle());
    }

    @Test
    void updateTodo_ShouldUpdateAndReturnMappedDTO() {
        when(todoMapper.toEntity(todoDTO)).thenReturn(todo);
        when(todoMapper.toDTO(todo)).thenReturn(todoDTO);
        when(todoRepository.update(todo)).thenReturn(1); // update returns rows affected

        TodoDTO result = todoService.updateTodo(1, todoDTO);

        assertEquals("Walk the dog home", result.getTitle());

    }

    @Test
    void deleteTodo_ShouldCallRepositoryDelete() {
        when(todoRepository.delete(1)).thenReturn(1);
        assertDoesNotThrow(() -> todoService.deleteTodo(1));
        verify(todoRepository).delete(1);
    }
}
