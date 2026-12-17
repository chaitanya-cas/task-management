package com.taskmanagement.service;

import java.util.List;

import com.taskmanagement.entity.Task;

public interface TaskService {

    Task createTask(Task task);

    List<Task> getAllTasks();

    Task getTaskById(Long id);

    Task updateTask(Long id, Task task);

    void deleteTask(Long id);
    
    List<Task> searchTasksByTitle(String title);
}