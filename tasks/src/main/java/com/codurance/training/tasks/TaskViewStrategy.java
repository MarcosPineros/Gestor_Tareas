package com.codurance.training.tasks;

import java.util.List;
import java.util.Map;

@FunctionalInterface
public interface TaskViewStrategy {
    
    Map<String, List<TaskDTO>> organize(List<Task> tasks);
}