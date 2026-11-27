package dev.teamone.consoleapp.commands;

import dev.teamone.core.AppComand;
import dev.teamone.core.AppModel;
import dev.teamone.core.CarBuilder;
import dev.teamone.core.CarValidator;

import java.util.Scanner;

public class AddCarCommand implements AppComand {
    private final CarValidator validator;
    private final AppModel appModel;

    public AddCarCommand(CarValidator validator, AppModel model) {
        this.validator = validator;
        this.appModel = model;
    }


    @Override
    public String getDescription() {
        return "Добавление нового автомобиля в коллекцию через консоль";
    }

    @Override
    public void execute() {
        var scanner = new Scanner(System.in);

        var newCar = new CarBuilder()
            .setCarProducer(scanString(scanner, "Производитель автомобиля"))
            .setCarModel(scanString(scanner, "Модель автомобиля"))
            .setCarPrice(scanInt(scanner, "Цена автомобиля"))
            .build();

        validator.validate(newCar);
        if (validator.isValid())
            appModel.getCars().add(newCar);
        else
            System.out.println("Не удалось зарегистрировать автомобиль:\t"
                    + validator.getValidationError());
    }

    private String scanString(Scanner scanner, String msg) {
        String result = "";
        while (result.isEmpty()) {
            System.out.print(msg + ":\t");
            result = scanner.nextLine().trim();
        }
        return result;
    }

    private int scanInt(Scanner scanner, String msg) {
        System.out.print(msg + ":\t");
        return scanner.nextInt();
    }
}
