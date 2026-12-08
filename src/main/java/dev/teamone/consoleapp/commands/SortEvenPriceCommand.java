package dev.teamone.consoleapp.commands;

import dev.teamone.core.AppComand;
import dev.teamone.core.AppModel;
import dev.teamone.sorting.EvenPriceSorter;

public class SortEvenPriceCommand implements AppComand {
    private final AppModel appModel;
    private final EvenPriceSorter sorter;

    public SortEvenPriceCommand(AppModel appModel) {
        this.appModel = appModel;
        this.sorter = new EvenPriceSorter();
    }

    @Override
    public String getDescription() {
        return "Сортирует автомобили с чётной ценой по возрастанию";
    }

    @Override
    public void execute() {
        sorter.sort(appModel.getCars());
    }
}
