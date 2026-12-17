package com.taskmanagement.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.taskmanagement.entity.Task;
import com.taskmanagement.repository.TaskRepository;
import com.taskmanagement.service.TaskService;
import com.taskmanagement.exception.TaskNotFoundException;

@Service
public class TaskServiceImpl implements TaskService {

	private final TaskRepository taskRepository;

	public TaskServiceImpl(TaskRepository taskRepository) {
		this.taskRepository = taskRepository;
	}

	@Override
	public Task createTask(Task task) {
		return taskRepository.save(task);
	}

	@Override
	public List<Task> getAllTasks() {
		return taskRepository.findAll();
	}

	@Override
	public Task getTaskById(Long id) {

		return taskRepository.findById(id)
				.orElseThrow(() -> new TaskNotFoundException("Task not found with ID: " + id));
	}

	@Override
	public Task updateTask(Long id, Task task) {

		Task existingTask = getTaskById(id);

		existingTask.setTitle(task.getTitle());
		existingTask.setDescription(task.getDescription());
		existingTask.setStatus(task.getStatus());
		existingTask.setPriority(task.getPriority());

		return taskRepository.save(existingTask);
	}

	@Override
	public void deleteTask(Long id) {
		Task task = getTaskById(id);
		taskRepository.delete(task);
	}
	
	@Override
	public List<Task> searchTasksByTitle(String title) {
	    return taskRepository.findByTitleContainingIgnoreCase(title);
	}
}