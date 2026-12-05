package com.codurance.training.tasks;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public final class ViewByDeadlineStrategy implements TaskViewStrategy {
    @Override
    public Map<String, List<TaskDTO>> organize(List<Task> tasks) {
        return tasks.stream()
            .filter(task -> task.deadline().isPresent())
            .sorted(Comparator.comparing(task -> task.deadline().orElseThrow().formatted()))
            .collect(Collectors.groupingBy(
                task -> task.deadline().orElseThrow().formatted(),
                LinkedHashMap::new,
                Collectors.mapping(Task::toDto, Collectors.toList())
            ));
    }
}