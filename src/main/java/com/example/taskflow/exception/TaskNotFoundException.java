package com.example.taskflow.exception;

public class TaskNotFoundException extends RuntimeException {
	public TaskNotFoundException(Long id) {
		super("Tarea no encontrada con ID: " + id);
	}
}
