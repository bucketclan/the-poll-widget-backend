package com.example.demo;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/todos")
public class TodoController {

    private final Map<Long, Todo> todos = new ConcurrentHashMap<>();
    private final AtomicLong idCounter = new AtomicLong();

    public TodoController() {
        // seed with some hardcoded data
        save(new Todo(null, "Buy groceries", false));
        save(new Todo(null, "Read a book", false));
        save(new Todo(null, "Finish projects", true));
        save(new Todo(null, "do something else", true));
    }

    @GetMapping
    public List<Todo> getAll() {
        return List.copyOf(todos.values());
    }

    @GetMapping("/{id}")
    public Todo getById(@PathVariable Long id) {
        return todos.get(id);
    }

    @PostMapping
    public Todo create(@RequestBody Todo todo) {
        return save(todo);
    }

    @PutMapping("/{id}")
    public Todo update(@PathVariable Long id, @RequestBody Todo updated) {
        Todo existing = todos.get(id);
        if (existing == null) return null;
        existing.setTitle(updated.getTitle());
        existing.setCompleted(updated.isCompleted());
        return existing;
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        todos.remove(id);
    }

    private Todo save(Todo todo) {
        Long id = idCounter.incrementAndGet();
        todo.setId(id);
        todos.put(id, todo);
        return todo;
    }
}