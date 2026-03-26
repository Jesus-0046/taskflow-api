package com.example.taskflow.service;

import com.example.taskflow.model.Task;
import com.example.taskflow.model.TaskStatus;
import com.example.taskflow.repository.TaskRepository;
import com.example.taskflow.exception.TaskNotFoundException;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TaskService {

	private final TaskRepository taskRepository;

	public TaskService(TaskRepository taskRepository) {
		this.taskRepository = taskRepository;
	}

	public List<Task> getAllTasks() {
		return taskRepository.findAll();
	}

	public Task getTaskById(Long id) {
		return taskRepository.findById(id)
				.orElseThrow(() -> new TaskNotFoundException(id));
	}

	public Task createTask(Task task) {
		return taskRepository.save(task);
	}

	public Task updateTask(Long id, Task taskDetails) {
		Task task = getTaskById(id);
		task.setTitle(taskDetails.getTitle());
		task.setDescription(taskDetails.getDescription());
		task.setStatus(taskDetails.getStatus());
		task.setDueDate(taskDetails.getDueDate());
		return taskRepository.save(task);
	}

	public void deleteTask(Long id) {
		Task task = getTaskById(id);
		taskRepository.delete(task);
	}

	public List<Task> getTasksByStatus(TaskStatus status) {
		return taskRepository.findByStatus(status);
	}

	public Task updateTaskStatus(Long id, TaskStatus status) {
		Task task = getTaskById(id);
		task.setStatus(status);
		return taskRepository.save(task);
	}
}