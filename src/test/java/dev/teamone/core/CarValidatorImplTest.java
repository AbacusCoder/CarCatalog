package dev.teamone.core;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CarValidatorImplTest {
    CarValidator validator = new CarValidatorImpl();

    private void assertInvalid(Car car) {
        validator.validate(car);
        assertFalse(validator.isValid());
        assertNotNull(validator.getValidationError());
    }
    private void assertValid(Car car) {
        validator.validate(car);
        assertTrue(validator.isValid());
    }

    @Test
    public void validCarPasses() {
        var car = new Car("Toyota", "AE86", 100_000);

        assertValid(car);
    }

    @Test
    public void emptyProducerIsInvalid() {
        var car = new Car("", "AE86", 100_000);
        assertInvalid(car);
    }
    @Test
    public void emptyModelIsInvalid() {
        var car = new Car("Toyota", "", 100_000);
        assertInvalid(car);
    }
    @Test
    public void negativePriceIsInvalid() {
        var car = new Car("Toyota", "AE86", -1);
        assertInvalid(car);
    }

    @Test
    public void validPassesAfterInvalid() {
        Car valid = new Car("Toyota", "AE86", 100_000),
            invalid = new Car("", "", -1);

        validator.validate(invalid);
        assertValid(valid);
    }

}