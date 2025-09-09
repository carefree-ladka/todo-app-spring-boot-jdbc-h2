package com.example.jdbc.todo.constants;

public final class SQLConstants {

    private SQLConstants() {
    }

    public static final String GET_ALL_TODOS = "SELECT * FROM todos";
    public static final String GET_TODO_BY_ID = "SELECT * FROM todos WHERE id = :id";
    public static final String SAVE_TODO = "INSERT INTO todos (title, completed) VALUES (:title, :completed)";
    public static final String UPDATE_TODO = "UPDATE todos SET title = :title, completed = :completed WHERE id = :id";
    public static final String DELETE_TODO = "DELETE FROM todos WHERE id = :id";
}
