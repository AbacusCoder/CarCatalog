package dev.teamone.consoleapp;

import dev.teamone.consoleapp.commands.*;
import dev.teamone.core.AppModel;
import dev.teamone.core.CarValidator;
import dev.teamone.core.CarValidatorImpl;
import dev.teamone.repository.*;

public class Main {
    private static final CarValidator carValidator = new CarValidatorImpl();
    static void main() {
        System.out.println("Введите 'help' для получения списка команд");

        AppModel appModel = new AppModel(new CustomCarList());
        var consoleHandler = new ConsoleCommandHandler();

        CarFileRepository repository = new CarFileRepository(carValidator);
        

        consoleHandler
                .addCommand("exit", new ExitCommand(consoleHandler))
                .addCommand("help", new HelpCommand(consoleHandler))
                .addCommand("load mocks", new LoadMocksCommand(appModel))
                .addCommand("print", new PrintCarsCommand(appModel))
                .addCommand("add", new AddCarCommand(carValidator, appModel))
                .addCommand("read all cars from file", new ReadAllCarCommand(repository, appModel))
                .addCommand("read cars with limit", new ReadLimitCarCommand(repository, appModel))
                .addCommand("write cars to file", new WriteAllCarCommand(repository, appModel))
                .addCommand("append car to file", new AppendCarCommand(repository, appModel))
                .addCommand("append cars to file", new AppendAllCarCommand(repository, appModel))
                .addCommand("generate random cars", new GenerateRandomCarsCommand(appModel))
                .run();
    }
}