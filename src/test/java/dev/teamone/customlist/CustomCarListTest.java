package dev.teamone.customlist;

import dev.teamone.core.Car;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CustomCarListTest {
    List<Car>
        list = new CustomCarList(),
        listWithBothCars = new CustomCarList();
    Car car = new Car("Toyota", "AE86", 100_000);
    Car car2 = new Car("Subaru", "Impreza wrx sti", 500_000);

    {
        listWithBothCars.addAll(List.of(car, car2));
    }

    @Test
    public void listByDefaultIsEmpty() {
        assertTrue(list.isEmpty());
        assertEquals(0, list.size());
    }

    @Test
    public void whenElementNotAddedItIsntContained() {
        assertFalse(list.contains(car));
    }

    @Test
    public void whenAddingElementListIsNotEmptyAndSizeIsHowMuchAdded() {
        list.add(car);

        assertFalse(list.isEmpty());
        assertEquals(1, list.size());

        list.add(car2);

        assertEquals(2, list.size());
    }

    @Test
    public void calculatesIndexProperly() {
        assertEquals(-1, list.indexOf(car));

        list.add(car);
        list.add(car2);
        list.add(car);
        assertEquals(0, list.indexOf(car));
        assertEquals(1, list.indexOf(car2));
        assertEquals(-1, list.indexOf(null));
    }

    @Test
    public void calculatesLastIndexProperly() {
        assertEquals(-1, list.lastIndexOf(car));

        list.add(car);
        list.add(car2);
        list.add(car);

        assertEquals(2, list.lastIndexOf(car));
    }

    @Test
    public void whenElementAddedToListItIsContained() {
        list.add(car);

        assertTrue(list.contains(car));
    }

    @Test
    public void whenClearCalledListBecameEmpty() {
        listWithBothCars.clear();
        assertTrue(listWithBothCars.isEmpty());
    }

    @Test
    public void whenRemoveAtIndexItRemoves() {
        listWithBothCars.remove(0);

        assertEquals(1, listWithBothCars.size());
        assertEquals(car2, listWithBothCars.get(0));
    }

    @Test
    public void whenRemovedItsSizeDecreasesAndEmptinessCountsProper() {
        listWithBothCars.remove(car);
        assertEquals(1, listWithBothCars.size());
        assertFalse(listWithBothCars.contains(car));
        assertTrue(listWithBothCars.contains(car2));
        assertFalse(listWithBothCars.isEmpty());

        listWithBothCars.remove(car2);
        assertEquals(0, listWithBothCars.size());
        assertTrue(listWithBothCars.isEmpty());
    }

    @Test
    public void canCastToArray() {
        var expected = new Car[] { car, car2 };
        list.add(car);
        list.add(car2);

        assertArrayEquals(expected, list.toArray());
        assertArrayEquals(expected, list.toArray(new Car[0]));
    }

    @Test
    public void castToArrayOfBigerSizeReturnsSameWithNulls() {
        var expected = new Car[] { car, car2, null, null };
        list.add(car);
        list.add(car2);

        assertArrayEquals(expected, list.toArray(new Car[4]));
    }

    @Test
    public void getReturnsValueIfIndexIsCorrect() {
        assertNull(list.get(0));

        list.add(car);
        assertEquals(car, list.get(0));
    }

    @Test
    public void setSetsElementAndReturnsPreviousValue() {
        list.add(car);

        assertEquals(car, list.set(0, car2));
        assertEquals(car2, list.get(0));
    }
    @Test
    void addWithIndexHigherThenExpectedWorksLikeAdd() {
        list.add(10, car);
        assertEquals(car, list.get(0));
    }
    @Test
    public void addWithIndexWorksProperly() {
        listWithBothCars.add(1, car);
        assertEquals(3, listWithBothCars.size());
        assertEquals(car, listWithBothCars.get(1));
    }
    @Test
    public void addWithNegativeIndexWorksLikeIndexZero() {
        list.add(-1, car);
        assertEquals(car, list.get(0));
    }

    @Test
    public void addAllAddsAllElementsInCollection() {
        list.addAll(listWithBothCars);
        assertArrayEquals(listWithBothCars.toArray(), list.toArray());
    }

    @Test
    public void addAllWithIndexWorksLikeAddAll() {
        var expected = new Car[] { car, car, car2, car2 };

        listWithBothCars.addAll(1, List.copyOf(listWithBothCars));

        assertArrayEquals(expected, listWithBothCars.toArray());
    }

    @Test
    public void retainAllRetains() {
        list.add(car);

        listWithBothCars.retainAll(list);

        assertArrayEquals(list.toArray(), listWithBothCars.toArray());
    }
}