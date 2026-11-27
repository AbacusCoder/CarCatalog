package dev.teamone.consoleapp.commands;

import dev.teamone.consoleapp.ConsoleCommandHandler;
import dev.teamone.core.AppComand;

public class HelpCommand implements AppComand {
    private final ConsoleCommandHandler handler;

    public HelpCommand(ConsoleCommandHandler handler) {
        this.handler = handler;
    }

    @Override
    public String getDescription() {
        return "Выводит все методы";
    }

    @Override
    public void execute() {
        var commands = handler.getCommands();
        System.out.println("Список команд:");

        commands.keySet().stream().sorted().forEach(key -> {
            var command = commands.get(key);
            var s = String.format("\t%s - %s", key, command.getDescription());
            System.out.println(s);
        });
    }
}
