package com.codurance.training.tasks;

import org.junit.jupiter.api.Test;

import com.condurance.training.console.CommandInput;
import com.condurance.training.console.TaskOutput;

import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TaskListCommandTest {

    @Test
    void executesDeadlineTodayViewAndDeleteCommands() {
        Clock fixedClock = Clock.fixed(Instant.parse("2026-12-05T10:00:00Z"), ZoneOffset.UTC);
        TaskBook taskBook = new TaskBook(fixedClock);

        Deque<String> lines = new ArrayDeque<>(List.of(
            "add task work T1 Prepare demo",
            "deadline T1 2026-12-05",
            "today",
            "view by deadline",
            "delete T1",
            "today",
            "quit"
        ));
        CommandInput input = lines::poll;

        List<String> printedLines = new ArrayList<>();
        TaskOutput output = new TaskOutput() {
            @Override
            public void printLine(String line) {
                printedLines.add(line);
            }

            @Override
            public void printPrompt() {
                
            }
        };

        TaskList cli = new TaskList(input, output, taskBook);
        cli.run();

        assertTrue(printedLines.contains("    [ ] T1: Prepare demo"));
        assertTrue(printedLines.contains("2026-12-05"));
    }
}