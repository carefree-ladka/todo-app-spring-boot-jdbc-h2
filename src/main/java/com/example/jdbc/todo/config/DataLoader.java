package com.example.jdbc.todo.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.example.jdbc.todo.entity.Todo;
import com.example.jdbc.todo.repository.TodoRepository;

@Component
public class DataLoader implements CommandLineRunner {

    private final TodoRepository repository;

    public DataLoader(TodoRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {

        if (!repository.findAll().isEmpty())
            return;

        System.out.println("🚀 Loading initial todos...");

        // Clear table (optional if you want fresh data on restart)
        // repository.deleteAll(); // only if you implement deleteAll()

        repository.save(new Todo(null, "Learn Spring Boot JDBC", false));
        repository.save(new Todo(null, "Build CRUD API", true));
        repository.save(new Todo(null, "Write Unit Tests", false));

        System.out.println("✅ Sample todos inserted");
    }
}
