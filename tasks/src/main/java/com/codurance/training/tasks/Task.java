package com.codurance.training.tasks;

import java.time.LocalDate;
import java.util.Objects;
import java.util.Optional;

public final class Task {
    private final TaskId id;
    private final ProjectName project;
    private final TaskDescription description;
    private final LocalDate createdDate;
    private boolean done;
    private Deadline deadline;

    public Task(TaskId id, ProjectName project, TaskDescription description, LocalDate createdDate) {
        this.id = Objects.requireNonNull(id);
        this.project = Objects.requireNonNull(project);
        this.description = Objects.requireNonNull(description);
        this.createdDate = Objects.requireNonNull(createdDate);
        this.done = false;
    }

    // Comandos CQS
    public void assignDeadline(Deadline deadline) {
        this.deadline = Objects.requireNonNull(deadline);
    }

    public void markDone() {
        this.done = true;
    }

    public void markUndone() {
        this.done = false;
    }

    // Consultas de dominio (sin exponer estado interno crudo)
    public boolean hasId(TaskId candidate) {
        return this.id.equals(candidate);
    }

    public boolean belongsTo(ProjectName candidateProject) {
        return this.project.equals(candidateProject);
    }

    public boolean isPending() {
        return !this.done;
    }

    public boolean isDueToday(LocalDate today) {
        return isPending() && deadline != null && deadline.esHoy(today);
    }

    public Optional<Deadline> deadline() {
        return Optional.ofNullable(deadline);
    }

    public LocalDate createdDate() {
        return createdDate;
    }

    public ProjectName project() {
        return project;
    }

    // Conversión controlada a DTO puro de infraestructura (sin lógica)
    public TaskDTO toDto() {
        return new TaskDTO(
            id.formatted(),
            project.formatted(),
            description.formatted(),
            done,
            createdDate.toString(),
            deadline != null ? deadline.formatted() : null
        );
    }
}