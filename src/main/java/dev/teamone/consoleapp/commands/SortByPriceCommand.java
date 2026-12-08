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
        return "Выводит в консоль все автомобили, отсортированные по цене";
    }

    @Override
    public void execute() {
        var sortByPrice = new BubbleSortWithComparator(appModel);
        //appModel.getCars().sort(Comparator.comparing(Car::producer)); // Встроенная сортировка, ради теста.
        sortByPrice.BubbleSort(appModel.getCars(), Comparator.comparing(Car::price));
    }
}
