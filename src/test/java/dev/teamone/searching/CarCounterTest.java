package dev.teamone.searching;

import dev.teamone.core.AppModel;
import dev.teamone.core.Car;
import org.junit.jupiter.api.Test;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

import static org.junit.jupiter.api.Assertions.*;

class CarCounterTest {
    private AppModel appModel;
    private CarCounter carCounter;

    public CarCounterTest() {
        List<Car> cars = new LinkedList<>();
        cars.add(new Car("Mazda",  "RX7",       700_000));
        cars.add(new Car("Toyota", "SW20",      800_000));
        cars.add(new Car("Mazda",  "RX8",       900_000));
        cars.add(new Car("Mazda",  "MX5",       950_000));
        cars.add(new Car("Nissan", "Silvia 14", 650_000));

        appModel = new AppModel(cars);
        carCounter = new CarCounter(appModel);
    }


    @Test
    public void canCreate() {
        assertNotNull(appModel);
        assertNotNull(carCounter);
    }

    @Test
    public void canCountByPredicate() {
        var countOfMazdas = carCounter.countBy(car -> car.producer().equalsIgnoreCase("mazda"));

        assertEquals(3, countOfMazdas);
    }

    @Test
    public void countingIsParallel() {
        var threads = new ConcurrentHashMap<Long, String>();

        carCounter.countBy(_ -> {
            var current = Thread.currentThread();
            var id = current.threadId();
            var info = current.getName();

            threads.put(id, info);
            return true;
        });

        int cores = Runtime.getRuntime().availableProcessors();
        var uniqueThreads = (long) threads.size();

        // Because it's may not parallelize in 1 core.
        assertTrue(cores == 1 || uniqueThreads > 1);
    }
}