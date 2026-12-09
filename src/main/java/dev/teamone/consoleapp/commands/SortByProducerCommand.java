package dev.teamone.consoleapp.commands;

import java.util.Comparator;
import dev.teamone.core.AppComand;
import dev.teamone.core.AppModel;
import dev.teamone.core.Car;
import dev.teamone.sorting.BubbleSortWithComparator;


public class SortByProducerCommand implements AppComand {

    private final AppModel appModel;

    public SortByProducerCommand(AppModel appModel) {

        this.appModel = appModel;
    }

    @Override
    public String getDescription() {
        return "Выводит в консоль все автомобили, отсортированные по Производителю";
    }

    @Override
    public void execute() {
        var sortByModel = new BubbleSortWithComparator(appModel);
        //appModel.getCars().sort(Comparator.comparing(Car::producer)); // Встроенная сортировка, ради теста.
        sortByModel.BubbleSort(appModel.getCars(), Comparator.comparing(Car::producer, String.CASE_INSENSITIVE_ORDER));
    }
}

