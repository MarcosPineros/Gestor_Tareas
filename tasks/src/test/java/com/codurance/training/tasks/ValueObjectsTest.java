package com.codurance.training.tasks;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ValueObjectsTest {

    @Test
    void projectNameTrimsAndComparesByValue() {
        ProjectName p1 = new ProjectName("  work  ");
        ProjectName p2 = new ProjectName("work");

        assertEquals(p1, p2);
        assertTrue(p1.sameAs(p2));
        assertThrows(IllegalArgumentException.class, () -> new ProjectName("   "));
    }

    @Test
    void taskDescriptionRejectsBlankOrNull() {
        TaskDescription desc = new TaskDescription("Write unit tests");

        assertEquals("Write unit tests", desc.formatted());
        assertThrows(IllegalArgumentException.class, () -> new TaskDescription(""));
        assertThrows(IllegalArgumentException.class, () -> new TaskDescription(null));
    }
}