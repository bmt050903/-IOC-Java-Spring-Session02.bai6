package com.example.taskmanagement.services.impl;

import com.example.taskmanagement.models.Task;
import com.example.taskmanagement.repositories.TaskRepository;
import com.example.taskmanagement.services.TaskService;
import com.example.taskmanagement.services.UserService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskServiceImpl implements TaskService {
    private final TaskRepository taskRepository;
    private final UserService userService;

    public TaskServiceImpl(TaskRepository taskRepository, UserService userService) {
        this.taskRepository = taskRepository;
        this.userService = userService;
    }
    @Override
    public List<Task> findAllTasks() {
        return taskRepository.findAll();
    }

    @Override
    public void save(Task task) {
        taskRepository.save(task);
    }

    @Override
    public Task update(int id, Task task) {
        return taskRepository.save(id, task);
    }

    @Override
    public Task delete(int id) {
        return taskRepository.deleteById(id);
    }
}
