package dev.teamone.customlist;

import dev.teamone.core.Car;


import java.util.*;

public class CustomCarList implements List<Car> {
    private Car[] buffer;
    private int writer;

    public CustomCarList() {
        buffer = new Car[256];
        writer = 0;
    }
    @Override
    public int size() {
        return writer;
    }

    @Override
    public boolean isEmpty() {
        return writer == 0;
    }

    @Override
    public boolean contains(Object o) {
        boolean isFound = false;
        if (o instanceof Car car)
            for (int i = 0; !isFound && i < writer; i++)
                isFound = car.equals(buffer[i]);

        return isFound;
    }

    @Override
    public Iterator<Car> iterator() {
        return new CustomCarListIterator(this);
    }

    @Override
    public Object[] toArray() {
        return Arrays.copyOfRange(buffer, 0, writer);
    }

    @Override
    public <T> T[] toArray(T[] a) {
        if (a.length < writer)
            return (T[]) toArray();

        System.arraycopy(buffer, 0, a, 0, writer);
        return a;
    }

    @Override
    public boolean add(Car car) {
        buffer[writer] = car;
        writer++;

        if (writer >= buffer.length)
            resize();

        return true;
    }

    @Override
    public boolean remove(Object o) {
        boolean isChanged = false;
        int foundIndex;

        do {
            foundIndex = indexOf(o);
            isChanged = isChanged || foundIndex >= 0;

            remove(foundIndex);
        } while (foundIndex >= 0);

        return isChanged;
    }

    @Override
    public boolean containsAll(Collection<?> c) {
        return c.stream()
            .map(this::contains)
            .reduce((a, b) -> a & b)
            .orElse(true);
    }

    @Override
    public boolean addAll(Collection<? extends Car> c) {
        for (Car car : c)
            add(car);

        return !c.isEmpty();
    }

    @Override
    public boolean addAll(int index, Collection<? extends Car> c) {
        if (index >= writer) {
            addAll(c);
            return true;
        }
        if (index < 0)
            index = 0;

        var prevWriter = writer;
        var delta = c.size();
        writer += delta;
        while (writer >= buffer.length)
            resize();

        for (int i = writer - 1; i >= prevWriter; i--) {
            buffer[i] = buffer[i - delta];
        }

        int offset = 0;
        for (Car car : c) {
            buffer[index + offset] = car;
            offset++;
        }

        return c.size() > 0;
    }

    @Override
    public boolean removeAll(Collection<?> c) {
        boolean isChanged = false;

        for (Object o : c)
            if (o instanceof Car car) {
                boolean isRemoved = remove(car);
                isChanged = isChanged || isRemoved;
            }

        return isChanged;
    }

    @Override
    public boolean retainAll(Collection<?> c) {
        boolean isChanged = false;
        var notRetained = Arrays.stream(buffer)
            .limit(writer)
            .filter(car -> !c.contains(car))
            .toList();

        for (Car car : notRetained) {
            isChanged = isChanged | remove(car);
        }

        return isChanged;
    }

    @Override
    public void clear() {
        writer = 0;
        buffer = new Car[256];
    }

    @Override
    public Car get(int index) {
        return index < 0 || index >= writer ? null : buffer[index];
    }

    @Override
    public Car set(int index, Car element) {
        if (index < 0 || index >= writer)
            return null;

        var prev = buffer[index];
        buffer[index] = element;
        return prev;
    }

    @Override
    public void add(int index, Car element) {
        if (index >= writer) {
            add(element);
            return;
        }
        if (index < 0)
            index = 0;

        writer++;
        if (writer >= buffer.length)
            resize();

        for (int i = writer - 1; i > index; i--)
            buffer[i] = buffer[i - 1];

        buffer[index] = element;
    }

    @Override
    public Car remove(int index) {
        if (writer > 0 && index == writer - 1) {
            writer--;
            var prev = buffer[index];
            buffer[writer] = null;
            return prev;
        }
        if (index == -1)
            return null;


        var prev = buffer[index];
        writer--;
        for (int i = index; i < writer; i++)
            buffer[i] = buffer[i + 1];

        buffer[writer] = null;

        return prev;
    }

    @Override
    public int indexOf(Object o) {
        for (int i = 0; i < writer; i++)
            if (buffer[i].equals(o))
                return i;

        return -1;
    }

    @Override
    public int lastIndexOf(Object o) {
        for (int i = writer - 1; i >= 0; i++)
            if (buffer[i].equals(o))
                return i;

        return -1;
    }

    @Override
    public ListIterator<Car> listIterator() {
        return new CustomCarListIterator(this);
    }

    @Override
    public ListIterator<Car> listIterator(int index) {
        return new CustomCarListIterator(this, index);
    }

    @Override
    public List<Car> subList(int fromIndex, int toIndex) {
        var result = new CustomCarList();

        if (fromIndex < 0)
            fromIndex = 0;
        if (fromIndex >= writer)
            fromIndex = writer - 1;
        if (toIndex >= writer)
            toIndex = writer - 1;

        for (int i = fromIndex; i < toIndex; i++)
            result.add(buffer[i]);

        return result;
    }

    private void resize() {
        buffer = Arrays.copyOf(buffer, buffer.length * 2);
    }

    private class CustomCarListIterator implements ListIterator<Car> {
        private final CustomCarList list;
        private int reader = 0;

        public CustomCarListIterator(CustomCarList list) {
            this.list = list;
        }

        public CustomCarListIterator(CustomCarList list, int index) {
            this.list = list;
            this.reader = index;
        }

        @Override
        public boolean hasNext() {
            return reader < list.size();
        }

        @Override
        public Car next() {
            return list.get(reader++);
        }

        @Override
        public boolean hasPrevious() {
            return reader >= 0;
        }

        @Override
        public Car previous() {
            return list.get(reader--);
        }

        @Override
        public int nextIndex() {
            return reader + 1;
        }

        @Override
        public int previousIndex() {
            return reader - 1;
        }

        @Override
        public void remove() {
            list.remove(reader);
        }

        @Override
        public void set(Car car) {
            list.set(reader, car);
        }

        @Override
        public void add(Car car) {
            list.add(reader, car);
        }
    }
}
