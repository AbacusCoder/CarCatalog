package dev.teamone.sorting;

import dev.teamone.core.Car;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class EvenPriceSorterTest {
    private final EvenPriceSorter sorter = new EvenPriceSorter();

    @Test
    void sortsEvenPricesAndKeepsOddPricesAtTheirPositions() {
        List<Car> cars = new ArrayList<>(List.of(
                new Car("A", "First", 450),
                new Car("B", "Second", 301),
                new Car("C", "Third", 200),
                new Car("D", "Fourth", 501),
                new Car("E", "Fifth", 400),
                new Car("F", "Sixth", 601)
        ));

        sorter.sort(cars);

        assertEquals(List.of(200, 301, 400, 501, 450, 601),
                cars.stream().map(Car::price).toList());
    }

    @Test
    void leavesListUnchangedWhenThereAreNoEvenPrices() {
        List<Car> cars = new ArrayList<>(List.of(
                new Car("A", "First", 101),
                new Car("B", "Second", 303),
                new Car("C", "Third", 505)
        ));

        sorter.sort(cars);

        assertEquals(List.of(101, 303, 505), cars.stream().map(Car::price).toList());
    }

    @Test
    void handlesEmptyList() {
        List<Car> cars = new ArrayList<>();

        sorter.sort(cars);

        assertEquals(List.of(), cars);
    }

    @Test
    void sortsDuplicateEvenPrices() {
        List<Car> cars = new ArrayList<>(List.of(
                new Car("A", "First", 8),
                new Car("B", "Second", 3),
                new Car("C", "Third", 2),
                new Car("D", "Fourth", 8)
        ));

        sorter.sort(cars);

        assertEquals(List.of(2, 3, 8, 8), cars.stream().map(Car::price).toList());
    }
}
