package com.taskmanager;

import com.taskmanager.repository.InMemoryTaskRepository;
import com.taskmanager.repository.TaskRepository;
import com.taskmanager.service.TaskService;

public class Main {
    public static void main(String[] args) {

        // 1. Creamos el repositorio
        TaskRepository repository = new InMemoryTaskRepository();

        // 2. Creamos el servicio y le inyectamos el repositorio
        TaskService taskService = new TaskService(repository);

        // 3. Registramos tareas
        taskService.createTask("Aprender Java");
        taskService.createTask("Aprender Spring Boot");
        taskService.createTask("Desarrollar una API REST");

        // 4. Completamos una tarea
        taskService.completeTask(1);

        // 5. Consultamos todas las tareas
        taskService.getAllTasks().forEach(System.out::println);
    }
}
