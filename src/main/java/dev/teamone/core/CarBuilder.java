package dev.teamone.core;

public class CarBuilder {
    private String producer, model;
    private int price = -1;

    public CarBuilder setCarProducer(String producer) {
        this.producer = producer;
        return this;
    }
    public CarBuilder setCarModel(String model) {
        this.model = model;
        return this;
    }
    public CarBuilder setCarPrice(int price) {
        this.price = price;
        return this;
    }

    public Car build() {
        if (price == -1 && producer == null && model == null)
            throw new RuntimeException("Some parameters are not set in car builder.");

        return new Car(producer, model, price);
    }
}
