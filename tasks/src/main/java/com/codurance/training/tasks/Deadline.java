package com.codurance.training.tasks;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Objects;

public final class Deadline {
	private final LocalDate date;

	public Deadline(String isoDate) {
		Objects.requireNonNull(isoDate, "Deadline date must not be null.");
		try {
			this.date = LocalDate.parse(isoDate);
		} catch (DateTimeParseException ex) {
			throw new IllegalArgumentException("Invalid date format. Expected YYYY-MM-DD.", ex);
		}
	}

	public boolean esHoy(LocalDate currentDate) {
		return this.date.equals(Objects.requireNonNull(currentDate));
	}

	public int comparar(Deadline other) {
		return this.date.compareTo(Objects.requireNonNull(other).date);
	}

	@Override
	public boolean equals(Object o) {
		if (this == o)
			return true;
		if (!(o instanceof Deadline other))
			return false;
		return date.equals(other.date);
	}

	@Override
	public int hashCode() {
		return Objects.hash(date);
	}

	public String formatted() {
		// TODO Auto-generated method stub
		return date.toString();
	}
}