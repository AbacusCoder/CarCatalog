package dev.teamone.sorting;

import dev.teamone.core.Car;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class EvenPriceSorter {

    public void sort(List<Car> cars) {
        List<Integer> evenPricePositions = new ArrayList<>();
        List<Car> evenPriceCars = new ArrayList<>();

        for (int i = 0; i < cars.size(); i++) {
            Car car = cars.get(i);
            if (car.price() % 2 == 0) {
                evenPricePositions.add(i);
                evenPriceCars.add(car);
            }
        }

        BubbleSortWithComparator.bubbleSort(evenPriceCars, Comparator.comparingInt(Car::price));

        for (int i = 0; i < evenPricePositions.size(); i++) {
            cars.set(evenPricePositions.get(i), evenPriceCars.get(i));
        }
    }
}
