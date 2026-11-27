package dev.teamone.core;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CarTest {
    @Test
    public void sameCarsAreEqual() {
        Car
            car1 = new Car("Toyota", "AE86", 100_000),
            car2 = new Car("Toyota", "AE86", 100_000);

        assertEquals(car1, car2);
        assertEquals(car1.hashCode(), car2.hashCode());
    }

    @Test
    public void differentCarsAreNotEqual() {
        Car
            car1 = new Car("Toyota", "AE86", 100_000),
            car2 = new Car("Toyota", "AE86", 100_000);

        assertEquals(car1, car2);
        assertEquals(car1.hashCode(), car2.hashCode());
    }

}