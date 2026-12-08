package dev.teamone.consoleapp.commands;

import dev.teamone.repository.CarRepository;
import java.util.Scanner;
import java.nio.file.Path;
import dev.teamone.core.Car;
import java.util.List;
import java.io.IOException;
import dev.teamone.core.AppComand;
import dev.teamone.core.AppModel;
import java.nio.file.InvalidPathException;

public class ReadAllCarCommand implements AppComand {
    private final CarRepository carRepository;
    private final AppModel appModel; 
    private final Scanner scanner;

    public ReadAllCarCommand(CarRepository carRepository, AppModel appModel, Scanner scanner){
        this.carRepository = carRepository;
        this.appModel = appModel;
        this.scanner = scanner;
    }

    public String getDescription(){
        return "Read all cars from file";
    }


    public void execute(){

        try{
            System.out.println("Enter the path to the file");

            String pathStr = scanner.nextLine().trim();
            Path path = Path.of(pathStr);

            List<Car> readCars = carRepository.readAll(path);

            List<Car> cars = appModel.getCars();

            System.out.println("Rewriting cars? (y/n)");

            String rewrite = scanner.nextLine().trim();

            if (rewrite.equalsIgnoreCase("y")) {
                cars.clear();
            } else if (!rewrite.equalsIgnoreCase("n")) {
                System.out.println("Invalid input. Please enter 'y' or 'n'");
                return;
            }

            cars.addAll(readCars);


            System.out.println("Cars successfully read from file: " + path.toString());
            return;

        }catch(IOException e){
            System.out.println("Error reading cars from file: " + e.getMessage());
            return;
        }catch(InvalidPathException e){
            System.out.println("Invalid path. Please enter a valid file path.");
            return;
        }
    }
}
