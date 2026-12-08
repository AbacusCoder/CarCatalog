package dev.teamone.consoleapp.commands;

import dev.teamone.repository.CarRepository;
import dev.teamone.consoleapp.CustomCarList;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import dev.teamone.core.AppModel;
import dev.teamone.core.AppComand;
import dev.teamone.core.Car;
import java.io.IOException;
import java.nio.file.InvalidPathException;

public class ReadLimitCarCommand implements AppComand {
    private final CarRepository carRepository;
    private final AppModel appModel;
    private final Scanner scanner;
    private int lastLimit = 0;
    private Path lastPath;

    public ReadLimitCarCommand(CarRepository carRepository, AppModel appModel, Scanner scanner) {
        this.carRepository = carRepository;
        this.appModel = appModel;
        this.scanner = scanner;
    }

    public String getDescription() {
        return "Read one or more cars from file";
    }

    public void execute() {
        try {
            System.out.println("Enter the path to the file:");
            Path path = Path.of(scanner.nextLine().trim());

            System.out.println("Enter the number of cars to read (1 or more):");
            int limit = Integer.parseInt(scanner.nextLine().trim());

            if (limit <= 0) {
                System.out.println("Limit must be greater than 0");
                return;
            }

            if (!path.equals(lastPath)) {
                lastLimit = 0;
                lastPath = path;
            }

            int start;
            boolean rewrite;
            if (lastLimit == -1) {
                rewrite = true;
                start = 0;
            } else {
                System.out.println("Rewrite cars? (y/n)");
                String answer = scanner.nextLine().trim();

                if (answer.equalsIgnoreCase("y")) {
                    rewrite = true;
                    start = 0;
                } else if (answer.equalsIgnoreCase("n")) {
                    rewrite = false;
                    start = lastLimit;
                } else {
                    System.out.println("Invalid input. Please enter 'y' or 'n'");
                    return;
                }
            }

            List<Car> page = new CustomCarList();
            int next = carRepository.read(path, page, start, limit);

            if (rewrite) {
                appModel.getCars().clear();
            }
            appModel.getCars().addAll(page);
            lastLimit = next;

            if (lastLimit == -1) {
                System.out.println("Reached end of file.");
            } else {
                System.out.println("Cars read from " + path + " with limit: " + limit);
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid number. Please enter an integer greater than 0");
        }catch(InvalidPathException e){
            System.out.println("Invalid path. Please enter a valid file path.");
        }
        catch (IllegalArgumentException e) {
            System.out.println("Error reading cars from file: " + e.getMessage());
        } catch(IOException e){
            System.out.println("Error reading cars from file: " + e.getMessage());
        }
    }
}
