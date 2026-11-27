package dev.teamone.core;

import dev.teamone.consoleapp.CustomCarList;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CustomCarListTest {
    List<Car> list = new CustomCarList();
    Car car = new Car("Toyota", "AE86", 100_000);

    @Test
    public void listByDefaultIsEmpty() {
        assertTrue(list.isEmpty());
        assertEquals(0, list.size());
    }

    @Test
    public void afterAddingElementListIsNotEmpty() {
        list.add(car);

        assertFalse(list.isEmpty());
        assertEquals(1, list.size());
    }
}