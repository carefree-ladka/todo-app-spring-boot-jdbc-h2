package com.example.jdbc.todo.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.example.jdbc.todo.dto.TodoDTO;
import com.example.jdbc.todo.service.TodoService;
import com.fasterxml.jackson.databind.ObjectMapper;

@WebMvcTest(TodoController.class)
class TodoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private TodoService todoService;

    @Autowired
    private ObjectMapper objectMapper;

    private TodoDTO todo1;
    private TodoDTO todo2;

    @BeforeEach
    void setUp() {
        todo1 = new TodoDTO();
        todo1.setId(1);
        todo1.setTitle("Walk the dog");
        todo1.setCompleted(false);

        todo2 = new TodoDTO();
        todo2.setId(2);
        todo2.setTitle("Talk to Priya");
        todo2.setCompleted(false);
    }

    @Test
    void getAllTodos_ShouldReturnList() throws Exception {
        Mockito.when(todoService.getAllTodos()).thenReturn(List.of(todo1, todo2));

        mockMvc.perform(get("/todos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(2))
                .andExpect(jsonPath("$[0].title").value("Walk the dog"))
                .andExpect(jsonPath("$[1].title").value("Talk to Priya"));
    }

    @Test
    void getTodoById_WhenExists_ShouldReturnTodo() throws Exception {
        Mockito.when(todoService.getTodoById(1)).thenReturn(todo1);

        mockMvc.perform(get("/todos/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Walk the dog"));
    }

    @Test
    void createTodo_ShouldReturnCreatedTodo() throws Exception {
        Mockito.when(todoService.createTodo(any(TodoDTO.class))).thenReturn(todo1);

        mockMvc.perform(post("/todos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(todo1)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Walk the dog"));
    }

    @Test
    void updateTodo_ShouldReturnUpdatedTodo() throws Exception {
        Mockito.when(todoService.updateTodo(eq(1), any(TodoDTO.class))).thenReturn(todo1);

        mockMvc.perform(put("/todos/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(todo1)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Walk the dog"));
    }

    @Test
    void deleteTodo_ShouldReturnNoContent() throws Exception {
        Mockito.doNothing().when(todoService).deleteTodo(1);

        mockMvc.perform(delete("/todos/1"))
                .andExpect(status().isNoContent());
    }
}
