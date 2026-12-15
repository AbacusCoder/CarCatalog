package dev.teamone.consoleapp;

import dev.teamone.consoleapp.commands.ReadAllCarCommand;
import dev.teamone.core.AppModel;
import dev.teamone.core.Car;
import dev.teamone.core.CarBuilder;
import dev.teamone.repository.CarRepository;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.io.IOException;
import java.io.InputStream;
import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;

public class ReadAllCarCommandTest {

    private final InputStream originalIn = System.in;

    @AfterEach
    void restoreSystemIn() {
        System.setIn(originalIn);
    }

    private void feedInput(String input) {
        System.setIn(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));
    }

    @Test
    public void testExecute_rewriteYes() throws IOException {
        List<Car> testAppCars = new ArrayList<>();

        Car carA = new CarBuilder()
            .setCarModel("MMM")
            .setCarProducer("LADA")
            .setCarPrice(100_000_000)
            .build();

        testAppCars.add(carA);

        AppModel appModel = new AppModel(testAppCars);

        feedInput("/test\ny\n");

        CarRepository carRepository = mock(CarRepository.class);

        Path path = Path.of("/test");

        List<Car> testOutputCars = new ArrayList<>();

        Car testCarB = new CarBuilder()
            .setCarModel("AE86")
            .setCarProducer("Toyota")
            .setCarPrice(100_000)
            .build();

        testOutputCars.add(testCarB);

        when(carRepository.readAll(path)).thenReturn(testOutputCars);

        ReadAllCarCommand readAllCarCommand = new ReadAllCarCommand(carRepository, appModel);

        readAllCarCommand.execute();

        assertEquals(1, appModel.getCars().size());
        assertEquals(testCarB, appModel.getCars().get(0));
    }

    @Test
    public void testExecute_rewriteNo() throws IOException {
        List<Car> testAppCars = new ArrayList<>();

        Car carA = new CarBuilder()
            .setCarModel("MMM")
            .setCarProducer("LADA")
            .setCarPrice(100_000_000)
            .build();

        testAppCars.add(carA);

        AppModel appModel = new AppModel(testAppCars);

        feedInput("/test\nn\n");

        CarRepository carRepository = mock(CarRepository.class);

        Path path = Path.of("/test");

        List<Car> testOutputCars = new ArrayList<>();

        Car CarB = new CarBuilder()
            .setCarModel("AE86")
            .setCarProducer("Toyota")
            .setCarPrice(100_000)
            .build();

        testOutputCars.add(CarB);

        when(carRepository.readAll(path)).thenReturn(testOutputCars);

        ReadAllCarCommand readAllCarCommand = new ReadAllCarCommand(carRepository, appModel);

        readAllCarCommand.execute();

        assertEquals(2, appModel.getCars().size());
        assertEquals(carA, appModel.getCars().get(0));
        assertEquals(CarB, appModel.getCars().get(1));
    }
}
