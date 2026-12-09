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
        return "Выводит в консоль все автомобили, отсортированные по Модели";
    }

    @Override
    public void execute() {
        var sortByModel = new BubbleSortWithComparator(appModel);
        //appModel.getCars().sort(Comparator.comparing(Car::producer)); // Встроенная сортировка, ради теста.
        sortByModel.BubbleSort(appModel.getCars(), Comparator.comparing(Car::model, String.CASE_INSENSITIVE_ORDER));
    }
}

