package com.codurance.training.tasks;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;

import com.condurance.training.console.CommandAction;
import com.condurance.training.console.CommandInput;
import com.condurance.training.console.ConsoleCommandInput;
import com.condurance.training.console.ConsoleTaskOutput;
import com.condurance.training.console.TaskOutput;

public final class TaskList implements Runnable {
    private static final String QUIT = "quit";

    private final CommandInput input;
    private final TaskOutput output;
    private final TaskBook taskBook;
    private final Map<String, CommandAction> commands;
    private final Map<String, TaskViewStrategy> viewStrategies;

    public TaskList(CommandInput input, TaskOutput output, TaskBook taskBook) {
        this.input = Objects.requireNonNull(input);
        this.output = Objects.requireNonNull(output);
        this.taskBook = Objects.requireNonNull(taskBook);

        this.viewStrategies = Map.of(
            "date", new ViewByDateStrategy(),
            "deadline", new ViewByDeadlineStrategy(),
            "project", new ViewByProjectStrategy()
        );

        this.commands = Map.of(
            "add", this::handleAdd,
            "check", args -> handleCompletion(args, true),
            "uncheck", args -> handleCompletion(args, false),
            "deadline", this::handleDeadline,
            "today", args -> handleToday(),
            "delete", this::handleDelete,
            "view", this::handleView,
            "help", args -> handleHelp()
        );
    }

    @Override
    public void run() {
        while (true) {
            output.printPrompt();
            String line = input.readLine();
            if (line == null || QUIT.equals(line.trim())) {
                break;
            }
            dispatch(line.trim());
        }
    }

    private void dispatch(String commandLine) {
        if (commandLine.isEmpty()) {
            return;
        }
        String[] parts = commandLine.split(" ", 2);
        String commandName = parts[0];
        String arguments = parts.length > 1 ? parts[1].trim() : "";

        CommandAction action = commands.get(commandName);
        if (action == null) {
            output.printLine(String.format("I don't know what the command \"%s\" is.", commandName));
            return;
        }

        try {
            action.execute(arguments);
        } catch (IllegalArgumentException | NoSuchElementException ex) {
            output.printLine(ex.getMessage());
        }
    }

    private void handleAdd(String arguments) {
        // add project <project>  o  add task <project> <ID> <description>
        String[] parts = arguments.split(" ", 4);
        if (parts.length < 4 || !"task".equals(parts[0])) {
            throw new IllegalArgumentException("Usage: add task <project> <ID> <description>");
        }
        taskBook.addTask(
            new TaskId(parts[2]),
            new ProjectName(parts[1]),
            new TaskDescription(parts[3])
        );
    }

    private void handleCompletion(String rawId, boolean done) {
        TaskId id = new TaskId(rawId);
        if (done) {
            taskBook.markTaskDone(id);
        } else {
            taskBook.markTaskUndone(id);
        }
    }

    private void handleDeadline(String arguments) {
        String[] parts = arguments.split(" ", 2);
        if (parts.length < 2) {
            throw new IllegalArgumentException("Usage: deadline <ID> <YYYY-MM-DD>");
        }
        taskBook.assignDeadline(new TaskId(parts[0]), new Deadline(parts[1]));
    }

    private void handleToday() {
        List<TaskDTO> dueToday = taskBook.findPendingDueToday();
        dueToday.forEach(this::printTask);
    }

    private void handleDelete(String rawId) {
        taskBook.deleteTask(new TaskId(rawId));
    }

    private void handleView(String arguments) {
        String[] parts = arguments.split(" ", 2);
        if (parts.length < 2 || !"by".equals(parts[0])) {
            throw new IllegalArgumentException("Usage: view by <date|deadline|project>");
        }
        TaskViewStrategy strategy = viewStrategies.get(parts[1]);
        if (strategy == null) {
            throw new IllegalArgumentException("Unknown view mode: " + parts[1]);
        }
        renderGrouped(taskBook.renderWith(strategy));
    }

    private void handleHelp() {
        output.printLine("Commands:");
        output.printLine("  view by project");
        output.printLine("  view by date");
        output.printLine("  view by deadline");
        output.printLine("  add task <project name> <task ID> <task description>");
        output.printLine("  check <task ID>");
        output.printLine("  uncheck <task ID>");
        output.printLine("  deadline <task ID> <YYYY-MM-DD>");
        output.printLine("  today");
        output.printLine("  delete <task ID>");
    }

    private void renderGrouped(Map<String, List<TaskDTO>> grouped) {
        grouped.forEach((header, items) -> {
            output.printLine(header);
            items.forEach(this::printTask);
            output.printLine("");
        });
    }

    private void printTask(TaskDTO dto) {
        char status = dto.done() ? 'x' : ' ';
        output.printLine(String.format("    [%c] %s: %s", status, dto.id(), dto.description()));
    }

    public static void main(String[] args) {
        CommandInput input = new ConsoleCommandInput(
            new BufferedReader(new InputStreamReader(System.in, java.nio.charset.StandardCharsets.UTF_8))
        );
        TaskOutput output = new ConsoleTaskOutput(
            new PrintWriter(new OutputStreamWriter(System.out, java.nio.charset.StandardCharsets.UTF_8), true)
        );
        TaskBook taskBook = new TaskBook(java.time.Clock.systemDefaultZone());
        new TaskList(input, output, taskBook).run();
    }
}