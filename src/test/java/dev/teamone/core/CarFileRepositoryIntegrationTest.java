package dev.teamone.core;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.IOException;
import java.nio.file.Path;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import dev.teamone.repository.CarFileRepository;
import java.util.List;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

import dev.teamone.consoleapp.CustomCarList;

public class CarFileRepositoryIntegrationTest {
    private CarFileRepository rep = new CarFileRepository(new CarValidatorImpl());

    @Test
    public void writeAll_writesCarLinesAndRewrite(@TempDir Path tempDir) throws IOException{
        Path file = tempDir.resolve("test.txt");

        List<Car> testCars = new CustomCarList();

         Car testCarA = new CarBuilder()
            .setCarModel("AE86")
            .setCarProducer("Toyota")
            .setCarPrice(100_000)
            .build();
        
         Car testCarB = new CarBuilder()
            .setCarModel("AE87")
            .setCarProducer("Toyota")
            .setCarPrice(100_000)
            .build();
        
         Car testCarC = new CarBuilder()
            .setCarModel("AE88")
            .setCarProducer("Toyota")
            .setCarPrice(100_000)
            .build();
        
        Car testCarD = new CarBuilder()
            .setCarModel("AE89")
            .setCarProducer("Toyota")
            .setCarPrice(100_000)
            .build();
        
        
        testCars.add(testCarA);
        testCars.add(testCarB);

        rep.writeAll(file, testCars);

        List<String> lines = Files.readAllLines(file, StandardCharsets.UTF_8);

        assertEquals(2, lines.size());
        assertEquals("Toyota;AE86;100000", lines.get(0));
        assertEquals("Toyota;AE87;100000", lines.get(1));

        testCars.clear();
        
        testCars.add(testCarC);
        testCars.add(testCarD);

        rep.writeAll(file, testCars);

        lines = Files.readAllLines(file, StandardCharsets.UTF_8);

        assertEquals(2, lines.size());
        assertEquals("Toyota;AE88;100000", lines.get(0));
        assertEquals("Toyota;AE89;100000", lines.get(1));

    }

    @Test
    public void writeAll_SkipInvalidLinesAndWriteValid(@TempDir Path tempDir) throws IOException {
        Path file = tempDir.resolve("test.txt");

        List<Car> testCars = new CustomCarList();

         Car testCarA = new CarBuilder()
            .setCarModel("AE86")
            .setCarProducer("Toyota")
            .setCarPrice(100_000)
            .build();
        
         Car testCarB = new CarBuilder()
            .setCarModel("AE87")
            .setCarProducer("Toyota")
            .setCarPrice(-1000)
            .build();

        testCars.add(testCarA);
        testCars.add(testCarB);

        rep.writeAll(file, testCars);

        List<String> lines = Files.readAllLines(file, StandardCharsets.UTF_8);

        assertEquals(1, lines.size());
        assertEquals("Toyota;AE86;100000", lines.get(0));
    }

    @Test
    public void writeAll_zeroElements_throwsIllegalArgumentException(@TempDir Path tempDir) throws IOException {
        Path file = tempDir.resolve("no_such_file.txt");

        assertThrows(IllegalArgumentException.class, () -> rep.writeAll(file, new CustomCarList()));
    }

    @Test
    public void writeAll_nullList_throwsIllegalArgumentException(@TempDir Path tempDir) throws IOException {
        Path file = tempDir.resolve("no_such_file.txt");

        assertThrows(IllegalArgumentException.class, () -> rep.writeAll(file, null));
    }

    @Test
    public void writeAll_throwsIOException(@TempDir Path tempDir) throws IOException {
        Path file = tempDir.resolve("no_such_dir").resolve("test.txt");

        List<Car> cars = new CustomCarList();
        cars.add(new CarBuilder()
            .setCarModel("AE86")
            .setCarProducer("Toyota")
            .setCarPrice(100_000)
            .build());

        assertThrows(IOException.class, () -> rep.writeAll(file, cars));
    }


    @Test
    public void readAll_ReadCarLines(@TempDir Path tempDir) throws IOException{

        Path file = tempDir.resolve("test.txt");

        Files.write(file, List.of(
            "Toyota;AE86;100000",
            "Toyota;AE87;200000"), StandardCharsets.UTF_8);
        
        List<Car> carsRead = rep.readAll(file);

        assertEquals(2, carsRead.size());

    }

    @Test
    public void readAll_ReadCorrectCarLinesAndScipIncorrect(@TempDir Path tempDir) throws IOException{

        Path file = tempDir.resolve("test.txt");

        Files.write(file, List.of(
            "Toyota;AE86;100000",
            "Toyota;AE87;-20000"), StandardCharsets.UTF_8);
        
        List<Car> carsRead = rep.readAll(file);

        assertEquals(1, carsRead.size());
    }

    @Test
    public void readAll_IOExceptiion(@TempDir Path tempDir) throws IOException {
        Path file = tempDir.resolve("no_such_file.txt");

        assertThrows(IOException.class, () -> rep.readAll(file));
    }



    @Test
    public void read_ReadCarLinesWithLimit(@TempDir Path tempDir) throws IOException{

        Path file = tempDir.resolve("test.txt");

        Files.write(file, List.of(
            "Toyota;AE86;100000",
            "Toyota;AE87;200000",
            "Toyota;AE88;200000",
            "Toyota;AE89;200000"),
            StandardCharsets.UTF_8);
        
        List<Car> carsRead = new CustomCarList();
        
        int end = rep.read(file, carsRead, 0, 2);
        
        assertEquals(2, end);
        assertEquals(2, carsRead.size());
        assertEquals(carsRead.get(0).model(), "AE86");
        assertEquals(carsRead.get(1).model(), "AE87");

        end = rep.read(file, carsRead, end, 2);
        
        assertEquals(4, end);
        assertEquals(4, carsRead.size());
        assertEquals(carsRead.get(0).model(), "AE86");
        assertEquals(carsRead.get(1).model(), "AE87");
        assertEquals(carsRead.get(2).model(), "AE88");
        assertEquals(carsRead.get(3).model(), "AE89");
        
        end = rep.read(file, carsRead, end, 2);
        assertEquals(-1, end);
        assertEquals(4, carsRead.size());

    }

    @Test
    public void read_ReadCorrectCarLinesAndScipIncorrect(@TempDir Path tempDir) throws IOException{

        Path file = tempDir.resolve("test.txt");

        Files.write(file, List.of(
            "Toyota;AE86;100000",
            "Toyota;AE87;-20000"), StandardCharsets.UTF_8);
        
        
         List<Car> carsRead = new CustomCarList();
        
        int end = rep.read(file, carsRead, 0, 2);
        
        assertEquals(-1, end);
        assertEquals(1, carsRead.size());
    }

    @Test
    public void read_zeroLimit_throwsIllegalArgumentException(@TempDir Path tempDir) {
        Path file = tempDir.resolve("test.txt");

        assertThrows(IllegalArgumentException.class,
            () -> rep.read(file, new CustomCarList(), 0, 0));
    }

    @Test
    public void read_nullList_throwsIllegalArgumentException(@TempDir Path tempDir) {
        Path file = tempDir.resolve("test.txt");

        assertThrows(IllegalArgumentException.class,
            () -> rep.read(file, null, 0, 2));
    }

    @Test
    public void read_nonExistentFile_throwsIOException(@TempDir Path tempDir) {
        Path file = tempDir.resolve("no_such_file.txt");

        assertThrows(IOException.class,
            () -> rep.read(file, new CustomCarList(), 0, 2));
    }

    @Test
    public void writeAll_then_readAll(@TempDir Path tempDir) throws IOException{
        Path file = tempDir.resolve("test.txt");

        Car testCarA = new CarBuilder()
            .setCarModel("AE86")
            .setCarProducer("Toyota")
            .setCarPrice(100_000)
            .build();
        
         Car testCarB = new CarBuilder()
            .setCarModel("AE87")
            .setCarProducer("Toyota")
            .setCarPrice(100_000)
            .build();

        List<Car> testWriteCar = new CustomCarList();
        testWriteCar.add(testCarA);
        testWriteCar.add(testCarB);

        rep.writeAll(file, testWriteCar);

        List<Car> testReadCar = rep.readAll(file);

        assertEquals(2, testReadCar.size());
        assertEquals("AE86", testReadCar.get(0).model());
        assertEquals("Toyota", testReadCar.get(0).producer());
        assertEquals(100_000, testReadCar.get(0).price());

        assertEquals("AE87", testReadCar.get(1).model());
        assertEquals("Toyota", testReadCar.get(1).producer());
        assertEquals(100_000, testReadCar.get(1).price());

    }


    @Test
    public void appendAll_appendAllCars(@TempDir Path tempDir) throws IOException{
        Path file = tempDir.resolve("test.txt");

         Files.write(file, List.of(
            "Toyota;AE86;100000",
            "Toyota;AE87;100000"), StandardCharsets.UTF_8);

         Car testCarA = new CarBuilder()
            .setCarModel("AE88")
            .setCarProducer("Toyota")
            .setCarPrice(100_000)
            .build();
        
         Car testCarB = new CarBuilder()
            .setCarModel("AE89")
            .setCarProducer("Toyota")
            .setCarPrice(100_000)
            .build();

        List<Car> testAppendCar = new CustomCarList();
        testAppendCar.add(testCarA);
        testAppendCar.add(testCarB);

        rep.appendAll(file, testAppendCar);

        List<String> lines = Files.readAllLines(file, StandardCharsets.UTF_8);

        assertEquals(4, lines.size());
        assertEquals("Toyota;AE86;100000", lines.get(0));
        assertEquals("Toyota;AE87;100000", lines.get(1));
        assertEquals("Toyota;AE88;100000", lines.get(2));
        assertEquals("Toyota;AE89;100000", lines.get(3));
    }

    @Test
    public void appendAll_appendCorrectCarsAndScipIncorrect(@TempDir Path tempDir) throws IOException{
        Path file = tempDir.resolve("test.txt");

        Files.write(file, List.of(
            "Toyota;AE86;100000",
            "Toyota;AE87;100000"), StandardCharsets.UTF_8);

         Car testCarA = new CarBuilder()
            .setCarModel("AE88")
            .setCarProducer("Toyota")
            .setCarPrice(100_000)
            .build();
        
         Car testCarB = new CarBuilder()
            .setCarModel("AE89")
            .setCarProducer("Toyota")
            .setCarPrice(-100_000)
            .build();

        List<Car> testAppendCar = new CustomCarList();
        testAppendCar.add(testCarA);
        testAppendCar.add(testCarB);

        rep.appendAll(file, testAppendCar);

        List<String> lines = Files.readAllLines(file, StandardCharsets.UTF_8);

        assertEquals(3, lines.size());
        assertEquals("Toyota;AE86;100000", lines.get(0));
        assertEquals("Toyota;AE87;100000", lines.get(1));
        assertEquals("Toyota;AE88;100000", lines.get(2));
    }

    @Test
    public void appendAll_zeroElements_throwsIllegalArgumentException(@TempDir Path tempDir) throws IOException {
        Path file = tempDir.resolve("no_such_file.txt");

        assertThrows(IllegalArgumentException.class, () -> rep.appendAll(file, new CustomCarList()));
    }

    @Test
    public void appendAll_nullList_throwsIllegalArgumentException(@TempDir Path tempDir) throws IOException {
        Path file = tempDir.resolve("no_such_file.txt");

        assertThrows(IllegalArgumentException.class, () -> rep.appendAll(file, null));
    }

    @Test
    public void appendAll_throwsIOException(@TempDir Path tempDir) throws IOException {
        Path file = tempDir.resolve("no_such_dir").resolve("test.txt");

        List<Car> cars = new CustomCarList();
        cars.add(new CarBuilder()
            .setCarModel("AE86")
            .setCarProducer("Toyota")
            .setCarPrice(100_000)
            .build());

        assertThrows(IOException.class, () -> rep.appendAll(file, cars));
    }

    
     @Test
    public void append_appendCar(@TempDir Path tempDir) throws IOException{
        Path file = tempDir.resolve("test.txt");

         Files.write(file, List.of(
            "Toyota;AE86;100000",
            "Toyota;AE87;100000"), StandardCharsets.UTF_8);

         Car testCarA = new CarBuilder()
            .setCarModel("AE88")
            .setCarProducer("Toyota")
            .setCarPrice(100_000)
            .build();
        

        rep.append(file, testCarA);

        List<String> lines = Files.readAllLines(file, StandardCharsets.UTF_8);

        assertEquals(3, lines.size());
        assertEquals("Toyota;AE86;100000", lines.get(0));
        assertEquals("Toyota;AE87;100000", lines.get(1));
        assertEquals("Toyota;AE88;100000", lines.get(2));
    }

    @Test
    public void append_notVallidCar_throwsIllegalArgumentException(@TempDir Path tempDir) throws IOException {
        Path file = tempDir.resolve("no_such_file.txt");

        Car testIncorrectCar = new CarBuilder()
            .setCarModel("AE89")
            .setCarProducer("Toyota")
            .setCarPrice(-100_000)
            .build();

        assertThrows(IllegalArgumentException.class, () -> rep.append(file, testIncorrectCar));
    }

    @Test
    public void append_nullCar_throwsIllegalArgumentException(@TempDir Path tempDir) throws IOException {
        Path file = tempDir.resolve("no_such_file.txt");

        assertThrows(IllegalArgumentException.class, () -> rep.append(file, null));
    }


    @Test
    public void append_throwsIOException(@TempDir Path tempDir) throws IOException {
        Path file = tempDir.resolve("no_such_dir").resolve("test.txt");
        
        Car testCar = new CarBuilder()
            .setCarModel("AE86")
            .setCarProducer("Toyota")
            .setCarPrice(100_000)
            .build();

        assertThrows(IOException.class, () -> rep.append(file, testCar));
    }

}
