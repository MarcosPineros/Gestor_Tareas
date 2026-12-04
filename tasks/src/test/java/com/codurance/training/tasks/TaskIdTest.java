package com.codurance.training.tasks;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TaskIdTest {

    @Test
    public void aceptaIdsAlfanumericos() {
        TaskId id1 = new TaskId("Task42");
        TaskId id2 = new TaskId("Task42");

        assertEquals(id1, id2);
        assertTrue(id1.esIgual("Task42"));
    }

    @Test
    public void rechazaCaracteresEspeciales() {
        assertThrows(IllegalArgumentException.class, () -> new TaskId("task 1"));
        assertThrows(IllegalArgumentException.class, () -> new TaskId("task-1"));
        assertThrows(IllegalArgumentException.class, () -> new TaskId("task_1!"));
        assertThrows(IllegalArgumentException.class, () -> new TaskId(""));
    }
}