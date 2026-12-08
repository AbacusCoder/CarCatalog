package dev.teamone.consoleapp.commands;

import dev.teamone.repository.CarRepository;
import dev.teamone.core.AppModel;
import java.nio.file.Path;
import java.util.Scanner;
import dev.teamone.core.AppComand;
import dev.teamone.core.Car;
import java.io.IOException;
import java.lang.IllegalArgumentException;
import java.nio.file.InvalidPathException;
import java.util.List;

public class AppendCar implements AppComand {
    private final CarRepository carRepository;
    private final AppModel appModel;
    private final Scanner scanner;


    public AppendCar(CarRepository carRepository, AppModel appModel, Scanner scanner) {
        this.carRepository = carRepository;
        this.appModel = appModel;
        this.scanner = scanner;
    }

    public String getDescription() {
        return "Append a car to the file";
    }

    public void execute(){
        try{

            List<Car> cars = appModel.getCars();

            if(cars.isEmpty()){
                System.out.println("No cars available to append.");
                return;
            }
            
            System.out.println("Enter the path to the file to append the car to:");
            String pathStr = scanner.nextLine().trim();
            Path path = Path.of(pathStr);

            
            for (int i = 0; i < cars.size(); i++) {
                System.out.println(i + ". " + cars.get(i));
            }

            System.out.println("Enter the index of the car to append:");
            int index = Integer.parseInt(scanner.nextLine().trim());

            if (index < 0 || index >= cars.size()) {
                System.out.println("Invalid index. Please enter a number between 0 and less than " + cars.size());
                return;
            }

            Car carToAppend = cars.get(index);

            carRepository.append(path, carToAppend);
            System.out.println("Car successfully appended to file: " + path.toString());
        }catch(IOException e){
            System.out.println("Error appending car to file: " + e.getMessage());
            return;
        }catch(InvalidPathException e ){
            System.out.println("Invalid path. Please enter a valid file path.");
            return;
        }
        catch(NumberFormatException e){
            System.out.println("Invalid number. Please enter an integer.");
            return;
        }catch(IllegalArgumentException e){
            System.out.println("Error appending car to file: " + e.getMessage());
            return;
        }
    }
}
