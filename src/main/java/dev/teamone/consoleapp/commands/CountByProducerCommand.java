package dev.teamone.consoleapp.commands;

import dev.teamone.core.AppComand;
import dev.teamone.core.AppModel;
import dev.teamone.searching.CarCounter;

import java.util.Scanner;

public class CountByProducerCommand implements AppComand {
    private final AppModel appModel;

    public CountByProducerCommand(AppModel appModel) {
        this.appModel = appModel;
    }
    @Override
    public String getDescription() {
        return "Счёт автомобилей от определённого производителя";
    }

    @Override
    public void execute() {
        var counter = new CarCounter(appModel);

        var scanner = new Scanner(System.in);
        System.out.print("Производитель автомобиля:\t");
        var producer = scanner.nextLine();

        var count = counter.countBy(car ->
            car.producer().equalsIgnoreCase(producer));

        if (count == 0)
            System.out.println("Не найдено");
        else {
            var result = String.format("Количество автомобилей '%s':\t%d", producer, count);
            System.out.println(result);
        }
    }
}
