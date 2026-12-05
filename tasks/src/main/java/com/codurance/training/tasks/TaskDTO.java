package com.codurance.training.tasks;

public record TaskDTO(String id, String project, String description, boolean done, String createdDate,
		String deadline) {
}