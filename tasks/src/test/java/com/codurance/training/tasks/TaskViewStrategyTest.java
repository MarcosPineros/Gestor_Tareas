package com.codurance.training.tasks;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class TaskViewStrategyTest {

    @Test
    void viewByProjectGroupsTasksByProjectName() {
        Task t1 = new Task(
            new TaskId("ID1"),
            new ProjectName("work"),
            new TaskDescription("Task 1"),
            LocalDate.of(2026, 12, 1)
        );
        Task t2 = new Task(
            new TaskId("ID2"),
            new ProjectName("home"),
            new TaskDescription("Task 2"),
            LocalDate.of(2026, 12, 2)
        );

        Map<String, List<TaskDTO>> grouped = new ViewByProjectStrategy().organize(List.of(t1, t2));

        assertEquals(List.of("work", "home"), List.copyOf(grouped.keySet()));
        assertEquals(1, grouped.get("work").size());
        assertEquals(1, grouped.get("home").size());
    }

    @Test
    void viewByDateOrdersByCreationDate() {
        Task later = new Task(
            new TaskId("L1"),
            new ProjectName("p"),
            new TaskDescription("Later"),
            LocalDate.of(2026, 12, 10)
        );
        Task earlier = new Task(
            new TaskId("E1"),
            new ProjectName("p"),
            new TaskDescription("Earlier"),
            LocalDate.of(2026, 12, 1)
        );

        Map<String, List<TaskDTO>> grouped = new ViewByDateStrategy().organize(List.of(later, earlier));

        assertEquals(List.of("2026-12-01", "2026-12-10"), List.copyOf(grouped.keySet()));
    }

    @Test
    void viewByDeadlineOrdersTasksWithDeadlinesChronologically() {
        Task lateTask = new Task(
            new TaskId("D2"),
            new ProjectName("p"),
            new TaskDescription("Late"),
            LocalDate.of(2026, 12, 1)
        );
        lateTask.assignDeadline(new Deadline("2026-12-20"));

        Task earlyTask = new Task(
            new TaskId("D1"),
            new ProjectName("p"),
            new TaskDescription("Early"),
            LocalDate.of(2026, 12, 1)
        );
        earlyTask.assignDeadline(new Deadline("2026-12-05"));

        Map<String, List<TaskDTO>> grouped = new ViewByDeadlineStrategy().organize(List.of(lateTask, earlyTask));

        assertEquals(List.of("2026-12-05", "2026-12-20"), List.copyOf(grouped.keySet()));
    }
}