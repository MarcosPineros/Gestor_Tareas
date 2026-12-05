package com.condurance.training.console;

import java.io.PrintWriter;
import java.util.Objects;

public final class ConsoleTaskOutput implements TaskOutput{
    private final PrintWriter writer;

    public ConsoleTaskOutput(PrintWriter writer) {
        this.writer = Objects.requireNonNull(writer);
    }

    @Override
    public void printLine(String line) {
        writer.println(line);
        writer.flush();
    }

    @Override
    public void printPrompt() {
        writer.print("> ");
        writer.flush();
    }
}