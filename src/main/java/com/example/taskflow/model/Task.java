package com.example.taskflow.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

@Entity
public class Task {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank(message = "El título es obligatorio")
	@Size(min = 3, max = 100, message = "El título debe tener entre 3 y 100 caracteres")
	private String title;

	@Size(max = 500, message = "La descripción no puede exceder 500 caracteres")
	private String description;

	@Enumerated(EnumType.STRING)
	private TaskStatus status = TaskStatus.PENDING;

	@FutureOrPresent(message = "La fecha límite no puede ser en el pasado")
	private LocalDateTime dueDate;

	private LocalDateTime createdAt = LocalDateTime.now();

	public Task() {}

	public Task(String title, String description, LocalDateTime dueDate) {
		this.title = title;
		this.description = description;
		this.dueDate = dueDate;
	}

	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }

	public String getTitle() { return title; }
	public void setTitle(String title) { this.title = title; }

	public String getDescription() { return description; }
	public void setDescription(String description) { this.description = description; }

	public TaskStatus getStatus() { return status; }
	public void setStatus(TaskStatus status) { this.status = status; }

	public LocalDateTime getDueDate() { return dueDate; }
	public void setDueDate(LocalDateTime dueDate) { this.dueDate = dueDate; }

	public LocalDateTime getCreatedAt() { return createdAt; }
	public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}