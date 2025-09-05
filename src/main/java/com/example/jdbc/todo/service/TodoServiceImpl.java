package com.example.jdbc.todo.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.jdbc.todo.dto.TodoDTO;
import com.example.jdbc.todo.entity.Todo;
import com.example.jdbc.todo.mapper.TodoMapper;
import com.example.jdbc.todo.repository.TodoRepository;

@Service
public class TodoServiceImpl implements TodoService {

    private final TodoRepository repository;
    private final TodoMapper mapper;

    public TodoServiceImpl(TodoRepository repository, TodoMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public List<TodoDTO> getAllTodos() {
        return repository.findAll()
                .stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public TodoDTO getTodoById(Integer id) {
        return repository.findById(id)
                .map(mapper::toDTO)
                .orElseThrow(() -> new RuntimeException("Todo not found with id " + id));
    }

    @Override
    public TodoDTO createTodo(TodoDTO dto) {
        Todo todo = mapper.toEntity(dto);
        repository.save(todo);
        return mapper.toDTO(todo);
    }

    @Override
    public TodoDTO updateTodo(Integer id, TodoDTO dto) {
        Todo todo = mapper.toEntity(dto);
        todo.setId(id);
        repository.update(todo);
        return mapper.toDTO(todo);
    }

    @Override
    public void deleteTodo(Integer id) {
        repository.delete(id);
    }
}
