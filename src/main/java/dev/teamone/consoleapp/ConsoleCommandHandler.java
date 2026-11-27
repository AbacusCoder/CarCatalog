package dev.teamone.consoleapp;

import dev.teamone.consoleapp.commands.ExitCommand;
import dev.teamone.consoleapp.commands.HelpCommand;
import dev.teamone.consoleapp.commands.LoadMocksCommand;
import dev.teamone.consoleapp.commands.PrintCarsCommand;
import dev.teamone.core.AppComand;
import dev.teamone.core.AppModel;
import dev.teamone.core.CarValidator;
import dev.teamone.core.CarValidatorImpl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class ConsoleCommandHandler {
    private final HashMap<String, AppComand> commands;
    private boolean isCouldStop = false;

    public ConsoleCommandHandler() {
        this.commands = new HashMap<>();
    }

    public void run() {
        isCouldStop = false;
        Scanner scanner = new Scanner(System.in);

        while (!isCouldStop) {
            System.out.print("Command:\t");
            String commandName = scanner.nextLine().trim();

            var cmd = commands.get(commandName);
            if (cmd == null)
                System.out.println(String.format("Команды '%s' не существует", commandName));
            else
                cmd.execute();
        }
    }

    public ConsoleCommandHandler addCommand(String name, AppComand command) {
        commands.put(name, command);

        return this;
    }
    public Map<String, AppComand> getCommands() {
        return commands;
    }

    public void stopExecution() {
        isCouldStop = true;
    }
}
