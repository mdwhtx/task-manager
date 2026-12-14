package edu.tasks;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Locale;

public final class TaskService {
    private final Map<Integer, Task> tasks = new LinkedHashMap<>();
    private int nextId = 1;

    public Task add(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title is required");
        }
        Task task = new Task(nextId++, title.strip());
        tasks.put(task.id(), task);
        return task;
    }
    public List<Task> list() { return new ArrayList<>(tasks.values()); }
    public Task complete(int id) {
        Task task = require(id);
        task.complete();
        return task;
    }
    public Task delete(int id) {
        Task task = require(id);
        tasks.remove(id);
        return task;
    }
    public List<Task> search(String query) {
        if (query.isBlank()) throw new IllegalArgumentException("Query is required");
        return tasks.values().stream()
                .filter(task -> task.title().toLowerCase(Locale.ROOT).contains(query.toLowerCase(Locale.ROOT)))
                .toList();
    }
    private Task require(int id) {
        Task task = tasks.get(id);
        if (task == null) throw new IllegalArgumentException("Task not found: " + id);
        return task;
    }
}
