package dev.teamone.searching;

import dev.teamone.core.AppModel;
import dev.teamone.core.Car;

import java.util.function.Predicate;

public class CarCounter {
    private final AppModel appModel;

    public CarCounter(AppModel appModel) {
        this.appModel = appModel;
    }

    public int countBy(Predicate<Car> predicate) {
        var counter = appModel.getCars().stream()
            .parallel()
            .filter(predicate)
            .count();

        return (int) counter;
    }
}
