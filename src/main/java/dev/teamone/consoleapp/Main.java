package dev.teamone.consoleapp;

import dev.teamone.consoleapp.commands.*;
import dev.teamone.core.AppModel;
import dev.teamone.core.CarValidator;
import dev.teamone.core.CarValidatorImpl;
import dev.teamone.customlist.CustomCarList;
import dev.teamone.repository.CarFileRepository;

public class Main {
    private static final CarValidator carValidator = new CarValidatorImpl();
    public static void main(String[] args) {
        System.out.println("Введите 'help' для получения списка команд");
        CarFileRepository repository = new CarFileRepository(carValidator);

        AppModel appModel = new AppModel(new CustomCarList());
        var consoleHandler = new ConsoleCommandHandler();

        consoleHandler
                .addCommand("exit", new ExitCommand(consoleHandler))
                .addCommand("help", new HelpCommand(consoleHandler))

                .addCommand("print", new PrintCarsCommand(appModel))
                .addCommand("add", new AddCarCommand(carValidator, appModel))
                .addCommand("erase", new EraseCommand(appModel))

                .addCommand("count by producer", new CountByProducerCommand(appModel))
                .addCommand("count by price", new CountByPriceCommand(appModel))

                .addCommand("sort even prices", new SortEvenPriceCommand(appModel))

                .addCommand("read all cars from file", new ReadAllCarCommand(repository, appModel))
                .addCommand("read cars with limit", new ReadLimitCarCommand(repository, appModel))
                .addCommand("write cars to file", new WriteAllCarCommand(repository, appModel))
                .addCommand("append car to file", new AppendCarCommand(repository, appModel))
                .addCommand("append cars to file", new AppendAllCarCommand(repository, appModel))

                .addCommand("generate random cars", new GenerateRandomCarsCommand(appModel))

                .addCommand("sort by model", new SortByModelCommand(appModel))
                .addCommand("sort by producer", new SortByProducerCommand(appModel))
                .addCommand("sort by price", new SortByPriceCommand(appModel))

                .run();
    }
}