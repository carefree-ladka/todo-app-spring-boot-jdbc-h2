package com.example.jdbc.todo.service;

import java.util.List;

import com.example.jdbc.todo.dto.TodoDTO;

public interface TodoService {
    List<TodoDTO> getAllTodos();

    TodoDTO getTodoById(Integer id);

    TodoDTO createTodo(TodoDTO dto);

    TodoDTO updateTodo(Integer id, TodoDTO dto);

    void deleteTodo(Integer id);

}
