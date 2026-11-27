package dev.teamone.core;

public class CarValidatorImpl implements CarValidator {
    private boolean isCarValid = true;
    private String errorMessage = "";

    @Override
    public void validate(Car car) {
        isCarValid = false;

        if (car.price() < 0)
            errorMessage = "Цена автомобиля не может быть отрицательной";
        else if (car.producer() == null || car.producer().isEmpty())
            errorMessage = "Не указан производитель";
        else if (car.model() == null || car.model().isEmpty())
            errorMessage = "Не указана модель автомобиля";
        else
            isCarValid = true;
    }

    @Override
    public boolean isValid() {
        return isCarValid;
    }

    @Override
    public String getValidationError() {
        return errorMessage;
    }
}
