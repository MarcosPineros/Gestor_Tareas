package com.codurance.training.tasks;

@FunctionalInterface
public interface CommandAction {
    void execute(String arguments);
}