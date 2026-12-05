package com.codurance.training.tasks;

import java.util.Objects;
import java.util.regex.Pattern;

public final class TaskId {
	private static final Pattern ALPHANUMERIC_ONLY = Pattern.compile("^[a-zA-Z0-9]+$");
	private final String value;

	public TaskId(String rawId) {
		if (rawId == null || !ALPHANUMERIC_ONLY.matcher(rawId).matches()) {
			throw new IllegalArgumentException(
					"Invalid ID: must be alphanumeric without spaces or special characters.");
		}
		this.value = rawId;
	}

	public boolean esIgual(String candidato) {
		return candidato != null && this.value.equals(candidato);
	}

	@Override
	public boolean equals(Object o) {
		if (this == o)
			return true;
		if (!(o instanceof TaskId other))
			return false;
		return value.equals(other.value);
	}

	@Override
	public int hashCode() {
		return Objects.hash(value);
	}

	public String getValue() {
		return this.value;
	}

	public String formatted() {
		// TODO Auto-generated method stub
		return value;
	}
}