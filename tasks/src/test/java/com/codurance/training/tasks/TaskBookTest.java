package com.codurance.training.tasks;

import org.junit.jupiter.api.Test;

import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class TaskBookTest {

    private final Clock fixedClock = Clock.fixed(
        Instant.parse("2026-12-05T10:00:00Z"),
        ZoneOffset.UTC
    );

    @Test
    void rejectsDuplicateCustomIds() {
        TaskBook book = new TaskBook(fixedClock);
        book.addTask(new TaskId("A1"), new ProjectName("secrets"), new TaskDescription("First"));

        assertThrows(IllegalArgumentException.class, () ->
            book.addTask(new TaskId("A1"), new ProjectName("secrets"), new TaskDescription("Second"))
        );
    }

    @Test
    void todayReturnsOnlyPendingTasksDueOnCurrentDate() {
        TaskBook book = new TaskBook(fixedClock);
        book.addTask(new TaskId("T1"), new ProjectName("work"), new TaskDescription("Pending today"));
        book.addTask(new TaskId("T2"), new ProjectName("work"), new TaskDescription("Done today"));
        book.addTask(new TaskId("T3"), new ProjectName("work"), new TaskDescription("Tomorrow"));

        book.assignDeadline(new TaskId("T1"), new Deadline("2026-12-05"));
        book.assignDeadline(new TaskId("T2"), new Deadline("2026-12-05"));
        book.assignDeadline(new TaskId("T3"), new Deadline("2026-12-06"));
        book.markTaskDone(new TaskId("T2"));

        List<TaskDTO> result = book.findPendingDueToday();

        assertEquals(1, result.size());
        assertEquals("T1", result.get(0).id());
    }

    @Test
    void deletesTaskPermanentlyAndThrowsIfMissing() {
        TaskBook book = new TaskBook(fixedClock);
        book.addTask(new TaskId("DEL1"), new ProjectName("home"), new TaskDescription("Clean"));

        book.deleteTask(new TaskId("DEL1"));

        assertThrows(NoSuchElementException.class, () -> book.deleteTask(new TaskId("DEL1")));
    }

    @Test
    void ordersTasksChronologicallyInViewByDeadline() {
        TaskBook book = new TaskBook(fixedClock);
        book.addTask(new TaskId("LATE"), new ProjectName("p"), new TaskDescription("Late"));
        book.addTask(new TaskId("EARLY"), new ProjectName("p"), new TaskDescription("Early"));
        book.addTask(new TaskId("NONE"), new ProjectName("p"), new TaskDescription("No deadline"));

        book.assignDeadline(new TaskId("LATE"), new Deadline("2026-12-20"));
        book.assignDeadline(new TaskId("EARLY"), new Deadline("2026-12-01"));

        Map<String, List<TaskDTO>> view = book.renderWith(new ViewByDeadlineStrategy());
        List<String> orderedKeys = List.copyOf(view.keySet());

        assertEquals(List.of("2026-12-01", "2026-12-20"), orderedKeys);
    }
}