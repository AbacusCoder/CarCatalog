package dev.teamone.consoleapp.commands;

import dev.teamone.repository.CarRepository;

import java.util.List;
import java.util.Scanner;
import java.nio.file.Path;
import dev.teamone.core.AppComand;
import dev.teamone.core.AppModel;
import dev.teamone.core.Car;

import java.io.IOException;
import java.lang.IllegalArgumentException;
import java.nio.file.InvalidPathException;

public class WriteAllCarCommand implements AppComand {
    private final CarRepository carRepository;
    private final AppModel appModel;
    private final Scanner scanner;

    public WriteAllCarCommand(CarRepository carRepository, AppModel appModel,Scanner scanner){
        this.carRepository = carRepository;
        this.appModel = appModel;
        this.scanner = scanner;
    }

    public String getDescription(){
        return "Write one or more cars to file and file rewrite";
    }

    public void execute(){
        try{

            List<Car> cars = appModel.getCars();

            if(cars.isEmpty()){
                System.out.println("No cars available to write.");
                return;
            }
        
            System.out.println("Enter the path to the file to write the cars to:");
            
            String pathStr = scanner.nextLine().trim();
            Path path = Path.of(pathStr);    
        
            carRepository.writeAll(path, cars);

            System.out.println("Cars succssfullt writed to file: " + path.toString());
        }catch(IOException e){
            System.out.println("Error writing cars to file: " + e.getMessage());
            return;
        }catch(InvalidPathException e){
            System.out.println("Invalid path. Please enter a valid file path.");
            return;
        }
        catch(IllegalArgumentException e){
            System.out.println("Error writing cars to file: " + e.getMessage());
            return;
        }

    }   


}
