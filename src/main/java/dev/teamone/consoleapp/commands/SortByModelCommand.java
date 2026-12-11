package dev.teamone.consoleapp.commands;

import java.util.Comparator;
import dev.teamone.core.AppComand;
import dev.teamone.core.AppModel;
import dev.teamone.core.Car;
import dev.teamone.sorting.BubbleSortWithComparator;


public class SortByModelCommand implements AppComand {

    private final AppModel appModel;

    public SortByModelCommand(AppModel appModel) {

        this.appModel = appModel;
    }

    @Override
    public String getDescription() {
        return "Сортирует список автомобилей по Модели";
    }

    @Override
    public void execute() {
        var sortByModel = new BubbleSortWithComparator(appModel);
        sortByModel.BubbleSort(appModel.getCars(), Comparator
                .comparing(Car::model, String.CASE_INSENSITIVE_ORDER)
                .thenComparing(Car::producer, String.CASE_INSENSITIVE_ORDER)
                .thenComparingInt(Car::price));
    }
}

