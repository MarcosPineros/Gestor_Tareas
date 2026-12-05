package com.condurance.training.console;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.Objects;

public final class ConsoleCommandInput implements CommandInput {
    private final BufferedReader reader;

    public ConsoleCommandInput(BufferedReader reader) {
        this.reader = Objects.requireNonNull(reader);
    }

    @Override
    public String readLine() {
        try {
            return reader.readLine();
        } catch (IOException e) {
            throw new UncheckedIOException("Error reading command from console", e);
        }
    }
}