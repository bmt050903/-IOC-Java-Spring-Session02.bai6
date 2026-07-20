package com.example.taskmanagement.services;

import com.example.taskmanagement.models.Task;

import java.util.List;

public interface TaskService {
    List<Task> findAllTasks();

    void save(Task task);

    Task update(int id, Task task);

    Task delete(int id);
}
