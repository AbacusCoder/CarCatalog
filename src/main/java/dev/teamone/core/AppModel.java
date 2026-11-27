package dev.teamone.core;

import java.util.Collection;
import java.util.List;

public class AppModel {
    private List<Car> cars;

    public AppModel(List<Car> cars) {

        this.cars = cars;
    }

    public List<Car> getCars() {
        return cars;
    }

    public void setCars(List<Car> cars) {
        this.cars = cars;
    }
}
