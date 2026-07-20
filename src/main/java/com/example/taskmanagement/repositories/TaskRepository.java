package com.example.taskmanagement.repositories;

import com.example.taskmanagement.models.Task;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class TaskRepository {
    private final List<Task> tasks = new ArrayList<>();

    public TaskRepository() {

        tasks.add(new Task(1, "CRUD User", "Create User API", "HIGH", 1));
        tasks.add(new Task(2, "CRUD Task", "Create Task API", "MEDIUM", 1));
        tasks.add(new Task(3, "Login", "Login Function", "HIGH", 2));
        tasks.add(new Task(4, "Register", "Register Function", "LOW", 2));
        tasks.add(new Task(5, "JWT", "JWT Authentication", "HIGH", 3));
        tasks.add(new Task(6, "Swagger", "API Documentation", "LOW", 1));
        tasks.add(new Task(7, "Docker", "Docker Project", "MEDIUM", 2));
        tasks.add(new Task(8, "Redis", "Redis Cache", "HIGH", 3));
        tasks.add(new Task(9, "Kafka", "Kafka Message Queue", "MEDIUM", 1));
        tasks.add(new Task(10, "JUnit", "Unit Testing", "LOW", 2));

    }

    public List<Task> findAll() {
        return tasks;
    }
    public void save(Task task) {
        tasks.add(task);
    }

    public Task findById(int id) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                return task;
            }
        }
        return null;
    }

    public Task save(int id, Task newTask) {

        Task oldTask = findById(id);

        if (oldTask == null) {
            return null;
        }

        oldTask.setTitle(newTask.getTitle());
        oldTask.setDescription(newTask.getDescription());
        oldTask.setPriority(newTask.getPriority());
        oldTask.setAssignedTo(newTask.getAssignedTo());

        return oldTask;
    }

    public Task deleteById(int id) {

        Task task = findById(id);

        if (task == null) {
            return null;
        }

        tasks.remove(task);

        return task;
    }

}
