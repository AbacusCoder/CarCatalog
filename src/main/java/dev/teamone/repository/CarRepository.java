package dev.teamone.repository;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import dev.teamone.core.Car;


public interface CarRepository {
    void writeAll(Path path, List<Car> cars) throws IOException;
    void append(Path path, Car car) throws IOException;
    void appendAll(Path path, List<Car> cars) throws IOException;
    int read(Path path, List<Car>  cars, int start, int limit) throws IOException;
    List<Car> readAll(Path path) throws IOException;
}