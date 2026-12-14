package dev.teamone.sorting;

import dev.teamone.consoleapp.commands.SortByModelCommand;
import dev.teamone.consoleapp.commands.SortByProducerCommand;
import dev.teamone.consoleapp.commands.SortByPriceCommand;
import dev.teamone.core.AppModel;
import dev.teamone.core.Car;
import dev.teamone.sorting.BubbleSortWithComparator;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.util.Comparator;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class BubbleSortWithComparatorTest {
    private AppModel appModel;
    private BubbleSortWithComparator bubbleSort;
    private SortByPriceCommand sortPrice;
    private SortByModelCommand sortModel;
    private SortByProducerCommand sortProducer;

    private List <Integer> numbers;
    private List <Integer> reversedNumbers;
    private List <Integer> alreadySortedNumbers;
    private List <Integer> duplicatedNumbers;
    private List <Integer> emptyList;
    private Comparator<Integer> numberComparator;
    private List<Car> cars;


    public BubbleSortWithComparatorTest() {
        numbers = new ArrayList<>(List.of(5, 2, 9, 1, 7));
        alreadySortedNumbers = new ArrayList<>(List.of(1, 2, 3, 4, 5));
        reversedNumbers = new ArrayList<>(List.of(5, 4, 3, 2, 1));
        duplicatedNumbers = new ArrayList<>(List.of(3, 1, 3, 2, 1));
        emptyList = new ArrayList<>(List.of());
        numberComparator = Integer::compare;
    }

    @BeforeEach
    public void setup() {

        cars = new ArrayList<>();
        cars.add(new Car("Mazda", "RX7", 700_000));
        cars.add(new Car("Toyota", "SW20", 800_000));
        cars.add(new Car("Mazda", "RX8", 900_000));
        cars.add(new Car("Mazda", "MX5", 950_000));
        cars.add(new Car("Nissan", "Silvia 14", 650_000));

        appModel = new AppModel(cars);

        bubbleSort = new BubbleSortWithComparator(appModel);
        sortPrice = new SortByPriceCommand(appModel);
        sortModel = new SortByModelCommand(appModel);
        sortProducer = new SortByProducerCommand(appModel);

    }

    @Test
    public void canCreate() {
        assertNotNull(appModel);
        assertNotNull(bubbleSort);
    }

    @Test
    public void canSortNumbersList() {
        BubbleSortWithComparator.BubbleSort(numbers, numberComparator);
        assertEquals(List.of(1, 2, 5, 7, 9), numbers);
    }

    @Test
    public void canSortAlreadySortedNumbersList() {
        BubbleSortWithComparator.BubbleSort(alreadySortedNumbers, numberComparator);
        assertEquals(List.of(1, 2, 3, 4, 5), alreadySortedNumbers);
    }

    @Test
    public void canSortReversedNumbersList() {
        BubbleSortWithComparator.BubbleSort(reversedNumbers, numberComparator);
        assertEquals(List.of(1, 2, 3, 4, 5), reversedNumbers);
    }

    @Test
    public void canSortDuplicatedNumbersList() {
        BubbleSortWithComparator.BubbleSort(duplicatedNumbers, numberComparator);
        assertEquals(List.of(1, 1, 2, 3, 3), duplicatedNumbers);
    }

    @Test
    public void canSortEmptyList() {
        BubbleSortWithComparator.BubbleSort(emptyList, numberComparator);
        assertEquals(List.of(), emptyList);
    }

    @Test
    public void canSortModelsByNaturalOrder() {
        sortModel.execute();

        List<Car> expectedCars = List.of(
                new Car("Mazda", "MX5", 950_000),
                new Car("Mazda", "RX7", 700_000),
                new Car("Mazda", "RX8", 900_000),
                new Car("Nissan", "Silvia 14", 650_000),
                new Car("Toyota", "SW20", 800_000)
        );
        assertEquals(expectedCars, cars);
    }

    @Test
    public void canSortProducersByNaturalOrder() {
        sortProducer.execute();

        List<Car> expectedCars = List.of(
                new Car("Mazda", "MX5", 950_000),
                new Car("Mazda", "RX7", 700_000),
                new Car("Mazda", "RX8", 900_000),
                new Car("Nissan", "Silvia 14", 650_000),
                new Car("Toyota", "SW20", 800_000)
        );
        assertEquals(expectedCars, cars);
    }

    @Test
    public void canSortByPrice() {
        sortPrice.execute();

        List<Car> expectedCars = List.of(
                new Car("Nissan", "Silvia 14", 650_000),
                new Car("Mazda", "RX7", 700_000),
                new Car("Toyota", "SW20", 800_000),
                new Car("Mazda", "RX8", 900_000),
                new Car("Mazda", "MX5", 950_000)
        );
        assertEquals(expectedCars, cars);
    }

    @Test
    public void canSortEqualModels() {
        cars.add(new Car("Nissan", "Silvia 14", 670_000));
        cars.add(new Car("Nissan", "Silvia 14", 665_000));
        cars.add(new Car("Citroen", "Silvia 14", 650_000));
        sortModel.execute();

        List<Car> expectedCars = List.of(
                new Car("Mazda", "MX5", 950_000),
                new Car("Mazda", "RX7", 700_000),
                new Car("Mazda", "RX8", 900_000),
                new Car("Citroen", "Silvia 14", 650_000),
                new Car("Nissan", "Silvia 14", 650_000),
                new Car("Nissan", "Silvia 14", 665_000),
                new Car("Nissan", "Silvia 14", 670_000),
                new Car("Toyota", "SW20", 800_000)
        );
        assertEquals(expectedCars, cars);
    }

    @Test
    public void canSortEqualProducers() {
        cars.add(new Car("Mazda", "MX7000", 999_999));
        cars.add(new Car("Mazda", "MX7000", 8));

        sortProducer.execute();

        List<Car> expectedCars = List.of(
                new Car("Mazda", "MX5", 950_000),
                new Car("Mazda", "MX7000", 8),
                new Car("Mazda", "MX7000", 999_999),
                new Car("Mazda", "RX7", 700_000),
                new Car("Mazda", "RX8", 900_000),
                new Car("Nissan", "Silvia 14", 650_000),
                new Car("Toyota", "SW20", 800_000)
        );
        assertEquals(expectedCars, cars);
    }

    @Test
    public void canSortEqualPrices() {
        cars.add(new Car("Mazda", "MX7000", 999_999));
        cars.add(new Car("Toyota", "SW20", 999_999));
        cars.add(new Car("Nissan", "SW20", 999_999));

        sortPrice.execute();

        List<Car> expectedCars = List.of(
                new Car("Nissan", "Silvia 14", 650_000),
                new Car("Mazda", "RX7", 700_000),
                new Car("Toyota", "SW20", 800_000),
                new Car("Mazda", "RX8", 900_000),
                new Car("Mazda", "MX5", 950_000),
                new Car("Mazda", "MX7000", 999_999),
                new Car("Nissan", "SW20", 999_999),
                new Car("Toyota", "SW20", 999_999)
        );
        assertEquals(expectedCars, cars);

    }
}
