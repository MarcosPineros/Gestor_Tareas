package com.codurance.training.tasks;

import java.util.Objects;

public final class ProjectName {
    private final String value;

    public ProjectName(String rawName) {
        if (rawName == null || rawName.isBlank()) {
            throw new IllegalArgumentException("Project name must not be blank.");
        }
        this.value = rawName.trim();
    }

    public boolean sameAs(ProjectName other) {
        return other != null && this.value.equals(other.value);
    }

    public String formatted() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ProjectName other)) return false;
        return value.equals(other.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}