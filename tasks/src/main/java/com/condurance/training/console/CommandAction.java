package com.condurance.training.console;

@FunctionalInterface
public interface CommandAction {
    void execute(String arguments);
}