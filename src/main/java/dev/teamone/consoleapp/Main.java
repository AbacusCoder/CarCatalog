package dev.teamone.consoleapp;

import dev.teamone.consoleapp.commands.*;
import dev.teamone.core.AppModel;
import dev.teamone.core.CarValidator;
import dev.teamone.core.CarValidatorImpl;

public class Main {
    private static final CarValidator carValidator = new CarValidatorImpl();
    public static void main(String[] args) {
        System.out.println("Введите 'help' для получения списка команд");

        AppModel appModel = new AppModel(new CustomCarList());
        var consoleHandler = new ConsoleCommandHandler();

        consoleHandler
                .addCommand("exit", new ExitCommand(consoleHandler))
                .addCommand("help", new HelpCommand(consoleHandler))
                .addCommand("load mocks", new LoadMocksCommand(appModel))
                .addCommand("print", new PrintCarsCommand(appModel))
                .addCommand("add", new AddCarCommand(carValidator, appModel))
                .addCommand("erase", new EraseCommand(appModel))
                .addCommand("count by producer", new CountByProducerCommand(appModel))
                .addCommand("count by price", new CountByPriceCommand(appModel))
                .addCommand("sort even prices", new SortEvenPriceCommand(appModel))
                .run();
    }
}