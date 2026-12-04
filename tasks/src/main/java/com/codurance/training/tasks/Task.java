
package com.codurance.training.tasks;

import java.time.LocalDate;
import java.util.Objects;
import java.util.Optional;

public final class Task {
    private final TaskId id;
    private final String project;
    private final String description;
    private final LocalDate createdDate;
    private boolean done;
    private Deadline deadline;

    public Task(TaskId id, String project, String description, LocalDate createdDate) {
        this.id = Objects.requireNonNull(id);
        this.project = Objects.requireNonNull(project);
        this.description = Objects.requireNonNull(description);
        this.createdDate = Objects.requireNonNull(createdDate);
        this.done = false;
    }

    public void setDeadline(Deadline deadline) {
        this.deadline = Objects.requireNonNull(deadline);
    }

    public void markDone() {
        this.done = true;
    }

    public boolean hasId(TaskId targetId) {
        return this.id.equals(targetId);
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

    public String projectName() {
        return project;
    }

    public String descriptionText() {
        return description;
    }

    public boolean isDone() {
        return done;
    }
    
    public String getId() {
        return id.getValue();
    }

    public String getDescription() {
        return description;
    }

    public void setDone(boolean done) {
        this.done = done;
    }
}