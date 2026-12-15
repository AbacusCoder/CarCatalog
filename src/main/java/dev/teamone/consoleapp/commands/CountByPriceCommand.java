package dev.teamone.consoleapp.commands;

import dev.teamone.core.AppComand;
import dev.teamone.core.AppModel;
import dev.teamone.searching.CarCounter;

import java.util.Scanner;

public class CountByPriceCommand implements AppComand {

    private final AppModel appModel;

    public CountByPriceCommand(AppModel appModel) {
        this.appModel = appModel;
    }
    @Override
    public String getDescription() {
        return "Посчитать автомобили в ценовом сегменте";
    }

    @Override
    public void execute() {
        var counter = new CarCounter(appModel);
        var scanner = new Scanner(System.in);

        System.out.println("Низ ценового диапазона:\t");
        var lowestPrice = scanner.nextInt();
        System.out.println("Верх ценового диапазона");
        var highestPrice = scanner.nextInt();

        var count = counter.countBy(car ->
            car.price() >= lowestPrice && car.price() <= highestPrice);

        if (count == 0)
            System.out.println("Не найдено");
        else {
            var result = String.format("Автомобилей в диапазоне [%d, %d]:\t%d", lowestPrice, highestPrice, count);
            System.out.println(result);
        }
    }
}
