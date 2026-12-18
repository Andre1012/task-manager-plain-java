package com.taskmanager.repository;

import com.taskmanager.model.Task;

import java.util.List;

// La interfaz establece un contrato que deberá cumplir cualquier clase que quiera funcionar como nuestro repositorio.
public interface TaskRepository {
    void save(Task task);

    List<Task> findAll();

    Task findById(Integer id);
}
