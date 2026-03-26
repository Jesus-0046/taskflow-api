package com.example.taskflow.controller;

import com.example.taskflow.model.Task;
import com.example.taskflow.model.TaskStatus;
import com.example.taskflow.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "*")
public class TaskController {

	private final TaskService taskService;

	public TaskController(TaskService taskService) {
		this.taskService = taskService;
	}

	@GetMapping
	public List<Task> getAllTasks() {
		return taskService.getAllTasks();
	}

	@GetMapping("/{id}")
	public ResponseEntity<Task> getTaskById(@PathVariable Long id) {
		return ResponseEntity.ok(taskService.getTaskById(id));
	}

	@GetMapping("/status/{status}")
	public List<Task> getTasksByStatus(@PathVariable TaskStatus status) {
		return taskService.getTasksByStatus(status);
	}

	@PostMapping
	public ResponseEntity<Task> createTask(@Valid @RequestBody Task task) {
		return new ResponseEntity<>(taskService.createTask(task), HttpStatus.CREATED);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Task> updateTask(@PathVariable Long id, @Valid @RequestBody Task task) {
		return ResponseEntity.ok(taskService.updateTask(id, task));
	}

	@PatchMapping("/{id}/status")
	public ResponseEntity<Task> updateTaskStatus(@PathVariable Long id, @RequestParam TaskStatus status) {
		return ResponseEntity.ok(taskService.updateTaskStatus(id, status));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
		taskService.deleteTask(id);
		return ResponseEntity.noContent().build();
	}
}