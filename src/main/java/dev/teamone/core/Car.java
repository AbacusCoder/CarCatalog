package dev.teamone.core;

public record Car(String producer, String model, int price) {

    @Override
    public String toString() {
        return String.format("%s %s: %d", producer, model, price);
    }
}
