package dev.teamone.consoleapp.commands;

import dev.teamone.consoleapp.ConsoleCommandHandler;
import dev.teamone.core.AppComand;

public class ExitCommand implements AppComand {
    private final ConsoleCommandHandler handler;

    public ExitCommand(ConsoleCommandHandler handler) {
        this.handler = handler;
    }

    @Override
    public String getDescription() {
        return "Выход из программы";
    }

    @Override
    public void execute() {
        handler.stopExecution();
    }
}
