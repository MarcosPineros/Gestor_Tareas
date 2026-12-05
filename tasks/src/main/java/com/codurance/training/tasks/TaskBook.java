package com.codurance.training.tasks;

import java.time.Clock;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.stream.Collectors;

public final class TaskBook {
    private final List<Task> tasks = new ArrayList<>();
    private final Clock clock;

    public TaskBook(Clock clock) {
        this.clock = Objects.requireNonNull(clock);
    }

    // Comando: crea una tarea con Value Objects del dominio
    public void addTask(TaskId id, ProjectName project, TaskDescription description) {
        TaskId validId = Objects.requireNonNull(id);
        ProjectName validProject = Objects.requireNonNull(project);
        TaskDescription validDescription = Objects.requireNonNull(description);

        boolean exists = tasks.stream().anyMatch(task -> task.hasId(validId));
        if (exists) {
            throw new IllegalArgumentException("Duplicate task ID.");
        }
        tasks.add(new Task(validId, validProject, validDescription, LocalDate.now(clock)));
    }

    // Comando: asigna fecha límite a una tarea existente
    public void assignDeadline(TaskId id, Deadline deadline) {
        Deadline validDeadline = Objects.requireNonNull(deadline);
        Task task = findTaskOrThrow(Objects.requireNonNull(id));
        task.assignDeadline(validDeadline);
    }

    // Comandos: marcar completada / pendiente
    public void markTaskDone(TaskId id) {
        findTaskOrThrow(Objects.requireNonNull(id)).markDone();
    }

    public void markTaskUndone(TaskId id) {
        findTaskOrThrow(Objects.requireNonNull(id)).markUndone();
    }

    // Comando: elimina permanentemente una tarea
    public void deleteTask(TaskId id) {
        TaskId validId = Objects.requireNonNull(id);
        boolean removed = tasks.removeIf(task -> task.hasId(validId));
        if (!removed) {
            throw new NoSuchElementException("Task not found.");
        }
    }

    // Consulta: tareas pendientes con fecha límite hoy
    public List<TaskDTO> findPendingDueToday() {
        LocalDate today = LocalDate.now(clock);
        return tasks.stream()
            .filter(task -> task.isDueToday(today))
            .map(Task::toDto)
            .toList();
    }

    // Consulta: ordenadas por fecha de creación
    public List<Task> listByCreationDate() {
        return tasks.stream()
            .sorted(Comparator.comparing(Task::createdDate))
            .toList();
    }

    // Consulta: agrupadas por proyecto
    public Map<ProjectName, List<Task>> groupByProject() {
        return tasks.stream()
            .collect(Collectors.groupingBy(
                Task::project,
                LinkedHashMap::new,
                Collectors.toList()
            ));
    }

    private Task findTaskOrThrow(TaskId id) {
        return tasks.stream()
            .filter(task -> task.hasId(id))
            .findFirst()
            .orElseThrow(() -> new NoSuchElementException("Task not found."));
    }
}