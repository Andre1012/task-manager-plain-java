package com.taskmanager.model;

public class Task {
    private static Integer idCounter = 0;
    private Integer id;
    private String title;
    private boolean completed;

    // Ojo aqui: El preincremento hace lo que buscamos, el postincremento
    // por otra parte haría que los id inicien en 0.
    // Además tanto el preincremento como el postincremento modifican el valor de
    // la variable original, por lo que  this.id = idCounter + 1 no funciona aquí
    // ya que no se estaría modificando idCounter y todos los id serian igual a 1

    public Task(){
        this.id = ++idCounter;
    }

    public Task(String title) {
        this();
        this.title = title;
        this.completed = false;
    }

    public Integer getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    @Override
    public String toString() {
        return "Task{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", completed=" + completed +
                '}';
    }
}
