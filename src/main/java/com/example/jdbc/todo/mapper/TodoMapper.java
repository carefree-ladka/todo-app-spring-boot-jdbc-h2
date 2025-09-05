package com.example.jdbc.todo.mapper;

import org.mapstruct.Mapper;

import com.example.jdbc.todo.dto.TodoDTO;
import com.example.jdbc.todo.entity.Todo;

@Mapper(componentModel = "spring")
public interface TodoMapper {

    TodoDTO toDTO(Todo todo);

    Todo toEntity(TodoDTO toDto);
}
