package dev.teamone.consoleapp;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.List;

import dev.teamone.core.AppModel;
import dev.teamone.core.Car;
import dev.teamone.core.CarBuilder;
import dev.teamone.customlist.CustomCarList;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import dev.teamone.consoleapp.commands.AppendCarCommand;
import dev.teamone.repository.CarRepository;

public class AppendCarCommandTest {

    private final InputStream originalIn = System.in;

    @AfterEach
    void restoreSystemIn() {
        System.setIn(originalIn);
    }

    private void feedInput(String input) {
        System.setIn(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));
    }

    @Test
    public void testExecute_verifyAppend() throws IOException {
        Car carA = new CarBuilder()
            .setCarModel("MMM")
            .setCarProducer("LADA")
            .setCarPrice(100_000_000)
            .build();

        feedInput("/test\n0\n");

        CarRepository repository = mock(CarRepository.class);

        List<Car> testList = new CustomCarList();
        testList.add(carA);
        AppModel appModel = new AppModel(testList);

        AppendCarCommand append = new AppendCarCommand(repository, appModel);

        append.execute();

        verify(repository).append(Path.of("/test"), carA);
    }

    @Test
    public void testExecute_CheckIOExceptionCatch() throws IOException {
        feedInput("/test\n0\n");

        CarRepository repository = mock(CarRepository.class);
        doThrow(new IOException("test")).when(repository).append(any(), any());

        Car carA = new CarBuilder()
            .setCarModel("MMM")
            .setCarProducer("LADA")
            .setCarPrice(100_000_000)
            .build();

        List<Car> testList = new CustomCarList();
        testList.add(carA);

        AppModel appModel = new AppModel(testList);

        AppendCarCommand append = new AppendCarCommand(repository, appModel);

        append.execute();

        verify(repository).append(any(), any());
    }

    @Test
    public void testExecute_EmptyListCars() throws IOException {
        feedInput("/test\n0\n");

        CarRepository repository = mock(CarRepository.class);

        List<Car> testList = new CustomCarList();

        AppModel appModel = new AppModel(testList);

        AppendCarCommand append = new AppendCarCommand(repository, appModel);

        append.execute();

        verify(repository, never()).append(any(), any());
    }

    @Test
    public void testExecute_InvalidIndex_Large() throws IOException {
        feedInput("/test\n1\n");

        CarRepository repository = mock(CarRepository.class);

        Car carA = new CarBuilder()
            .setCarModel("MMM")
            .setCarProducer("LADA")
            .setCarPrice(100_000_000)
            .build();

        List<Car> testList = new CustomCarList();
        testList.add(carA);

        AppModel appModel = new AppModel(testList);

        AppendCarCommand append = new AppendCarCommand(repository, appModel);

        append.execute();

        verify(repository, never()).append(any(), any());
    }

    @Test
    public void testExecute_InvalidIndex_Less() throws IOException {
        feedInput("/test\n-1\n");

        CarRepository repository = mock(CarRepository.class);

        Car carA = new CarBuilder()
            .setCarModel("MMM")
            .setCarProducer("LADA")
            .setCarPrice(100_000_000)
            .build();

        List<Car> testList = new CustomCarList();
        testList.add(carA);

        AppModel appModel = new AppModel(testList);

        AppendCarCommand append = new AppendCarCommand(repository, appModel);

        append.execute();

        verify(repository, never()).append(any(), any());
    }

    @Test
    public void testExecute_InvalidIndex_NotNumber() throws IOException {
        feedInput("/test\ntestNumber\n");

        CarRepository repository = mock(CarRepository.class);

        Car carA = new CarBuilder()
            .setCarModel("MMM")
            .setCarProducer("LADA")
            .setCarPrice(100_000_000)
            .build();

        List<Car> testList = new CustomCarList();
        testList.add(carA);

        AppModel appModel = new AppModel(testList);

        AppendCarCommand append = new AppendCarCommand(repository, appModel);

        append.execute();

        verify(repository, never()).append(any(), any());
    }
}
