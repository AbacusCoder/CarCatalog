package dev.teamone.consoleapp.commands;

import java.util.Comparator;
import dev.teamone.core.AppComand;
import dev.teamone.core.AppModel;
import dev.teamone.core.Car;

import dev.teamone.sorting.BubbleSortWithComparator;

public class SortByPriceCommand implements AppComand {
    private final AppModel appModel;
    public SortByPriceCommand(AppModel appModel) {

        this.appModel = appModel;
    }
    @Override
    public String getDescription() {
        return "Сортирует список автомобилей по цене";
    }

    @Override
    public void execute() {
        var sortByPrice = new BubbleSortWithComparator(appModel);
        sortByPrice.BubbleSort(appModel.getCars(), Comparator
                .comparing(Car::price)
                .thenComparing(Car::producer, String.CASE_INSENSITIVE_ORDER)
                .thenComparing(Car::model, String.CASE_INSENSITIVE_ORDER));
    }
}
