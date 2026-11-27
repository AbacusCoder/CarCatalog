package dev.teamone.core;

public interface CarValidator {
    void validate(Car car);
    boolean isValid();
    String getValidationError();
}
