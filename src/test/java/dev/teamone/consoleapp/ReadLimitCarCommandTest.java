package dev.teamone.consoleapp;

import dev.teamone.consoleapp.commands.ReadLimitCarCommand;
import dev.teamone.core.AppModel;
import dev.teamone.core.Car;
import dev.teamone.core.CarBuilder;
import dev.teamone.repository.CarRepository;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.*;
import java.util.ArrayList;
import java.util.List;
import java.io.IOException;
import java.io.InputStream;
import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;

public class ReadLimitCarCommandTest {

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

        Car testCarB = new CarBuilder()
            .setCarModel("AE86")
            .setCarProducer("Toyota")
            .setCarPrice(100_000)
            .build();

        CarRepository carRepository = mock(CarRepository.class);

        when(carRepository.read(any(Path.class), any(), anyInt(), anyInt()))
            .thenAnswer(invocation -> {
                List<Car> page = (List<Car>) invocation.getArgument(1);
                page.add(testCarB);
                return 1;
            });

        ReadLimitCarCommand readLimitCarCommand = new ReadLimitCarCommand(carRepository, appModel);

        feedInput("/test\n1\ny\n");
        readLimitCarCommand.execute();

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

        Car carB = new CarBuilder()
            .setCarModel("AE86")
            .setCarProducer("Toyota")
            .setCarPrice(100_000)
            .build();

        CarRepository carRepository = mock(CarRepository.class);

        when(carRepository.read(any(Path.class), any(), anyInt(), anyInt()))
            .thenAnswer(invocation -> {
                List<Car> page = (List<Car>) invocation.getArgument(1);
                page.add(carB);
                return 1;
            });

        ReadLimitCarCommand readLimitCarCommand = new ReadLimitCarCommand(carRepository, appModel);

        feedInput("/test\n1\nn\n");
        readLimitCarCommand.execute();

        assertEquals(2, appModel.getCars().size());
        assertEquals(carA, appModel.getCars().get(0));
        assertEquals(carB, appModel.getCars().get(1));
    }

    @Test
    public void testExecute_rewriteNoAndPagination() throws IOException {
        List<Car> testAppCars = new ArrayList<>();

        Car carA = new CarBuilder()
            .setCarModel("MMM")
            .setCarProducer("LADA")
            .setCarPrice(100_000_000)
            .build();

        testAppCars.add(carA);

        AppModel appModel = new AppModel(testAppCars);

        Car testCarB = new CarBuilder()
            .setCarModel("AE86")
            .setCarProducer("Toyota")
            .setCarPrice(100_000)
            .build();

        Car testCarC = new CarBuilder()
            .setCarModel("AE87")
            .setCarProducer("Toyota")
            .setCarPrice(100_000)
            .build();

        Car testCarD = new CarBuilder()
            .setCarModel("AE88")
            .setCarProducer("Toyota")
            .setCarPrice(100_000)
            .build();

        Car testCarE = new CarBuilder()
            .setCarModel("AE89")
            .setCarProducer("Toyota")
            .setCarPrice(100_000)
            .build();

        CarRepository carRepository = mock(CarRepository.class);
        ReadLimitCarCommand readLimitCarCommand = new ReadLimitCarCommand(carRepository, appModel);

        when(carRepository.read(any(Path.class), any(), anyInt(), anyInt()))
            .thenAnswer(invocation -> {
                List<Car> page = (List<Car>) invocation.getArgument(1);
                page.add(testCarB);
                return 1;
            });

        feedInput("/test\n1\nn\n");
        readLimitCarCommand.execute();

        assertEquals(2, appModel.getCars().size());
        assertEquals(carA, appModel.getCars().get(0));
        assertEquals(testCarB, appModel.getCars().get(1));

        when(carRepository.read(any(Path.class), any(), anyInt(), anyInt()))
            .thenAnswer(invocation -> {
                List<Car> page = (List<Car>) invocation.getArgument(1);
                page.add(testCarC);
                page.add(testCarD);
                return 2;
            });

        feedInput("/test\n2\nn\n");
        readLimitCarCommand.execute();

        assertEquals(4, appModel.getCars().size());
        assertEquals(carA, appModel.getCars().get(0));
        assertEquals(testCarB, appModel.getCars().get(1));
        assertEquals(testCarC, appModel.getCars().get(2));
        assertEquals(testCarD, appModel.getCars().get(3));

        when(carRepository.read(any(Path.class), any(), anyInt(), anyInt()))
            .thenAnswer(invocation -> {
                List<Car> page = (List<Car>) invocation.getArgument(1);
                page.add(testCarE);
                return 1;
            });

        feedInput("/test\n1\nn\n");
        readLimitCarCommand.execute();

        assertEquals(5, appModel.getCars().size());
        assertEquals(carA, appModel.getCars().get(0));
        assertEquals(testCarB, appModel.getCars().get(1));
        assertEquals(testCarC, appModel.getCars().get(2));
        assertEquals(testCarD, appModel.getCars().get(3));
        assertEquals(testCarE, appModel.getCars().get(4));
    }

    @Test
    public void testExecute_rewriteYesAndPagination() throws IOException {
        List<Car> testAppCars = new ArrayList<>();

        Car carA = new CarBuilder()
            .setCarModel("MMM")
            .setCarProducer("LADA")
            .setCarPrice(100_000_000)
            .build();

        testAppCars.add(carA);

        AppModel appModel = new AppModel(testAppCars);

        Car testCarB = new CarBuilder()
            .setCarModel("AE86")
            .setCarProducer("Toyota")
            .setCarPrice(100_000)
            .build();

        Car testCarC = new CarBuilder()
            .setCarModel("AE87")
            .setCarProducer("Toyota")
            .setCarPrice(100_000)
            .build();

        Car testCarD = new CarBuilder()
            .setCarModel("AE88")
            .setCarProducer("Toyota")
            .setCarPrice(100_000)
            .build();

        Car testCarE = new CarBuilder()
            .setCarModel("AE89")
            .setCarProducer("Toyota")
            .setCarPrice(100_000)
            .build();

        CarRepository carRepository = mock(CarRepository.class);
        ReadLimitCarCommand readLimitCarCommand = new ReadLimitCarCommand(carRepository, appModel);

        when(carRepository.read(any(Path.class), any(), anyInt(), anyInt()))
            .thenAnswer(invocation -> {
                List<Car> page = (List<Car>) invocation.getArgument(1);
                page.add(testCarB);
                return 1;
            });

        feedInput("/test\n1\ny\n");
        readLimitCarCommand.execute();

        assertEquals(1, appModel.getCars().size());
        assertEquals(testCarB, appModel.getCars().get(0));

        when(carRepository.read(any(Path.class), any(), anyInt(), anyInt()))
            .thenAnswer(invocation -> {
                List<Car> page = (List<Car>) invocation.getArgument(1);
                page.add(testCarC);
                page.add(testCarD);
                return 2;
            });

        feedInput("/test\n2\ny\n");
        readLimitCarCommand.execute();

        assertEquals(2, appModel.getCars().size());
        assertEquals(testCarC, appModel.getCars().get(0));
        assertEquals(testCarD, appModel.getCars().get(1));

        when(carRepository.read(any(Path.class), any(), anyInt(), anyInt()))
            .thenAnswer(invocation -> {
                List<Car> page = (List<Car>) invocation.getArgument(1);
                page.add(testCarE);
                return 1;
            });

        feedInput("/test\n1\ny\n");
        readLimitCarCommand.execute();

        assertEquals(1, appModel.getCars().size());
        assertEquals(testCarE, appModel.getCars().get(0));
    }
}
