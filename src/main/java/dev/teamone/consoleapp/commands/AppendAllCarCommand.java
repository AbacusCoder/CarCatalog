package dev.teamone.consoleapp.commands;

import dev.teamone.repository.CarRepository;
import dev.teamone.core.AppComand;

import java.nio.file.Path;
import java.util.Scanner;
import java.io.IOException;
import java.nio.file.InvalidPathException;

import dev.teamone.core.AppModel;

public class AppendAllCarCommand implements AppComand {
    private final CarRepository carRepository;
    private final AppModel appModel;
    private final Scanner scanner;

    public AppendAllCarCommand(CarRepository carRepository, AppModel appModel, Scanner scanner){
        this.carRepository = carRepository;
        this.appModel = appModel;
        this.scanner = scanner;
    }

    public String getDescription(){
        return "Append all cars to file";
    }

    public void execute(){
        try{

            if(appModel.getCars().isEmpty()){
                System.out.println("No cars available to append.");
                return;
            }

            System.out.println("Enter the path to the file to write the cars to:");
            

            String pathStr = scanner.nextLine().trim();
            Path path = Path.of(pathStr);

            carRepository.appendAll(path, appModel.getCars());

            System.out.println("Cars successfully appended to file: " + path.toString());
            return;
            
        }catch(IOException e){
            System.out.println("Error appending cars to file: " + e.getMessage());
            return;
        }catch(InvalidPathException e ){
            System.out.println("Invalid path. Please enter a valid file path.");
            return;
        }catch(IllegalArgumentException e){
            System.out.println("Error appending cars to file: " + e.getMessage());
            return;
        }
    
    }

}
