package dev.teamone.repository;

import java.nio.file.Files;
import java.util.Optional;
import java.util.stream.Stream;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;
import dev.teamone.core.Car;
import dev.teamone.core.CarBuilder;
import dev.teamone.core.CarValidator;
import dev.teamone.consoleapp.CustomCarList;

public class CarFileRepository implements CarRepository{
    private final CarValidator validator;

    public CarFileRepository(CarValidator validator) {
        this.validator = validator;
    }

    public List<Car> readAll(Path path) throws IOException {
        
        List<Car> cars = new CustomCarList();

        try(Stream<String> linesCar = Files.lines(path)) {
            linesCar.map(carStr -> deserialize(carStr))
            .filter(carOpt -> !carOpt.isEmpty())
            .map(carOpt -> carOpt.get())
            .filter(car -> {
                validator.validate(car);
                return validator.isValid();
            })
            .forEach(car -> cars.add(car));
        }

        return cars;
    }

    public int read(Path path, List<Car> cars, int start, int limit) throws IOException {
    if (limit <= 0) {
        throw new IllegalArgumentException("Limit must be greater than 0");
    }

    if(cars == null){
        throw new IllegalArgumentException("Cars list is null");
    }

    int sizeBefore = cars.size();

    try (Stream<String> linesCar = Files.lines(path)) {
        linesCar
            .map(this::deserialize)
            .flatMap(Optional::stream)
            .filter(car -> {
                validator.validate(car);
                return validator.isValid();
            })
            .skip(start)
            .limit(limit)
            .forEach(cars::add);
    }

    int read = cars.size() - sizeBefore;

    if (read < limit) {
        return -1; 
    }
    return start + read; 
}


    public void writeAll(Path path, List<Car> cars) throws IOException{

        if(cars == null || cars.isEmpty()){
            throw new IllegalArgumentException("Cars list is null or empty");
        }

        List<String> linesCar = cars.stream()
        .filter(car -> {
            if(car == null){
                return false;
            }
            validator.validate(car);
            return validator.isValid();
        })
        .map(car -> serialize(car))
        .toList();

        if(linesCar.isEmpty()){
            throw new IllegalArgumentException("No valid cars to write");
        }

        Files.write(path, linesCar, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
    }

    public void append(Path path, Car car) throws IOException{

        if(car == null){
            throw new IllegalArgumentException("Car is null");
        }
        
        validator.validate(car);

        if(!validator.isValid()){
            throw new IllegalArgumentException("Car is not valid");
        }

        Files.write(path, List.of(serialize(car)), StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }

     public void appendAll(Path path, List<Car> cars) throws IOException{

        if(cars == null || cars.isEmpty()){
            throw new IllegalArgumentException("Cars list is null or empty");
        }

        List<String> linesCar = cars.stream()
        .filter(car -> {
            if(car == null){
                return false;
            }
            validator.validate(car);
            return validator.isValid();
        })
        .map(car -> serialize(car))
        .toList();

        if(linesCar.isEmpty()){
            throw new IllegalArgumentException("No valid cars to write");
        }

        Files.write(path, linesCar, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }


    private Optional<Car> deserialize(String line){
        String[] parts = line.split(";");

        if(parts.length != 3){
            return Optional.empty();
        }

        for(int i =0; i < parts.length; i++){
            parts[i] = parts[i].trim();
        }

        try{
            Optional<Car> carReturnOpt = Optional.of(new CarBuilder()
                    .setCarProducer(parts[0])
                    .setCarModel(parts[1])
                    .setCarPrice(Integer.parseInt(parts[2]))
                    .build());
            return carReturnOpt;
        }catch (NumberFormatException e){
            return Optional.empty();
        }
    }

    private String serialize(Car car){
        return car.producer() + ";" + car.model() + ";" + String.valueOf(car.price());
    }
}