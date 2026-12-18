package com.taskmanager.repository;

import com.taskmanager.model.Task;

import java.util.ArrayList;
import java.util.List;

// En este caso la clase se encarga de interactuar con el Arraylist que es nuestro medio de almacenamiento de las Tasks
public class InMemoryTaskRepository implements TaskRepository{

    private final List<Task> tasks = new ArrayList<>();

    @Override
    public void save(Task task) {
        tasks.add(task);
    }

    @Override
    public List<Task> findAll() {
        return tasks;
    }

    @Override
    public Task findById(Integer id) {
        return tasks.stream()
                .filter(task -> task.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}
