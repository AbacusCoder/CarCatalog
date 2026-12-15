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
import dev.teamone.consoleapp.commands.AppendAllCarCommand;
import dev.teamone.repository.CarRepository;

public class AppendAllCarCommandTest {

    private final InputStream originalIn = System.in;

    @AfterEach
    void restoreSystemIn() {
        System.setIn(originalIn);
    }

    private void feedInput(String input) {
        System.setIn(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));
    }

    @Test
    public void testExecute_verifyAppendAll() throws IOException {
        Car carA = new CarBuilder()
            .setCarModel("MMM")
            .setCarProducer("LADA")
            .setCarPrice(100_000_000)
            .build();

        feedInput("/test\n");

        CarRepository repository = mock(CarRepository.class);

        List<Car> testList = new CustomCarList();
        testList.add(carA);
        AppModel appModel = new AppModel(testList);

        AppendAllCarCommand appendAll = new AppendAllCarCommand(repository, appModel);

        appendAll.execute();

        verify(repository).appendAll(Path.of("/test"), testList);
    }

    @Test
    public void testExecute_CheckIOExceptionCatch() throws IOException {
        feedInput("/test\n");

        CarRepository repository = mock(CarRepository.class);
        doThrow(new IOException("test")).when(repository).appendAll(any(), any());

        Car carA = new CarBuilder()
            .setCarModel("MMM")
            .setCarProducer("LADA")
            .setCarPrice(100_000_000)
            .build();

        List<Car> testList = new CustomCarList();
        testList.add(carA);

        AppModel appModel = new AppModel(testList);

        AppendAllCarCommand appendAll = new AppendAllCarCommand(repository, appModel);

        appendAll.execute();

        verify(repository).appendAll(any(), any());
    }

    @Test
    public void testExecute_EmptyListCars() throws IOException {
        feedInput("/test\n");

        CarRepository repository = mock(CarRepository.class);

        List<Car> testList = new CustomCarList();

        AppModel appModel = new AppModel(testList);

        AppendAllCarCommand appendAll = new AppendAllCarCommand(repository, appModel);

        appendAll.execute();

        verify(repository, never()).appendAll(any(), any());
    }
}
