package dev.teamone.core;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CarBuilderTest {
    CarBuilder builder = new CarBuilder();

    @Test
    public void builderBuildsCar() {
        var car = builder
            .setCarModel("AE86")
            .setCarProducer("Toyota")
            .setCarPrice(100_000)
            .build();

        assertEquals("AE86", car.model());
        assertEquals("Toyota", car.producer());
        assertEquals(100_000, car.price());
    }
}