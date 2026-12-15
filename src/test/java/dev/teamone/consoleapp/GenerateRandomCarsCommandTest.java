package dev.teamone.consoleapp;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;

import dev.teamone.core.AppModel;
import dev.teamone.customlist.CustomCarList;
import org.junit.jupiter.api.Test;
import dev.teamone.consoleapp.commands.GenerateRandomCarsCommand;


public class GenerateRandomCarsCommandTest {

     private void feedInput(String input) {
        System.setIn(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));
    }
    
    @Test
    public void execute_EnterIncorrectCount(){
        AppModel appModel = new AppModel(new CustomCarList());

        GenerateRandomCarsCommand generateCom = new GenerateRandomCarsCommand(appModel);

        feedInput("0\n");
        generateCom.execute();

        assertEquals(0, appModel.getCars().size());
    } 

    @Test
    public void execute_EnterNotNumber(){
        AppModel appModel = new AppModel(new CustomCarList());

        GenerateRandomCarsCommand generateCom = new GenerateRandomCarsCommand(appModel);

        feedInput("aaaa\n");
        generateCom.execute();

        assertEquals(0, appModel.getCars().size());
    }

    @Test
    void execute_validCount_carsAdded() {
        AppModel appModel = new AppModel(new CustomCarList());

        GenerateRandomCarsCommand generateCom = new GenerateRandomCarsCommand(appModel);

        feedInput("3\n");
        generateCom.execute();

        assertEquals(3, appModel.getCars().size());
    }
}
