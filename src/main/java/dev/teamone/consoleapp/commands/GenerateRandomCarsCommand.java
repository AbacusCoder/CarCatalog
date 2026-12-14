package dev.teamone.consoleapp.commands;

import dev.teamone.core.AppModel;
import dev.teamone.core.AppComand;
import dev.teamone.core.Car;
import dev.teamone.core.CarBuilder;

import java.util.List;
import java.util.Random;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class GenerateRandomCarsCommand implements AppComand {
    private final AppModel appModel;
    private final Random random = new Random();
    private final String[] baseModel = {
        "Camry", "Skyline R34", "Granta", "X5", "Model S", "Focus",
        "Supra", "Charger", "Civic", "Niva", "Golf", "Mustang"
    };

    private final String[] baseProducer = {
            "Toyota", "Nissan", "LADA", "BMW", "Tesla", "Ford", "TeamOneCar"
    };

    private final int[] basePrice = {
            350_000, 3_000_000, 600_000, 5_000_000, 1_000_000, 
            2_800_000, 450_000, 1_900_000
    };

    public GenerateRandomCarsCommand(AppModel appModel){
        this.appModel = appModel;
    }

    public String getDescription(){
        return "Генерирует случайные машины";
    }

    private Car generateRandomCar(){
       
        int randomIndexProducer = random.nextInt(baseProducer.length);
        int randomIndexModel = random.nextInt(baseModel.length);
        int randomIndexPrice = random.nextInt(basePrice.length);

        return new CarBuilder()
        .setCarProducer(baseProducer[randomIndexProducer])
        .setCarModel(baseModel[randomIndexModel])
        .setCarPrice(basePrice[randomIndexPrice])
        .build();
    }

    public void execute(){
        try{
            Scanner scanner = new Scanner(System.in);

            System.out.println("Enter count Cars for generate(1 or more)");

            int count = Integer.parseInt(scanner.nextLine().trim());

            if(count < 1){
                System.out.println("Entered incorrect count");
                return;
            }

            List<Car> carsRandom = Stream.generate(this::generateRandomCar)
                .limit(count)
                .collect(Collectors.toList());

            appModel.getCars().addAll(carsRandom);

             System.out.println("Cars succesfull generated");
        }catch(NumberFormatException e){
            System.out.println("Entered incorrect count");
            return;
        }
    }
}
