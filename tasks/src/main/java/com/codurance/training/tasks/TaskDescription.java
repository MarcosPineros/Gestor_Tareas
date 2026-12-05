package com.codurance.training.tasks;

import java.util.Objects;

public final class TaskDescription {
    private final String value;

    public TaskDescription(String rawDescription) {
        if (rawDescription == null || rawDescription.isBlank()) {
            throw new IllegalArgumentException("Task description must not be blank.");
        }
        this.value = rawDescription.trim();
    }

    public String formatted() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof TaskDescription other)) return false;
        return value.equals(other.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}