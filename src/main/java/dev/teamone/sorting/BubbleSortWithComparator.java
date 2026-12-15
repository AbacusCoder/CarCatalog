package dev.teamone.sorting;
import java.util.Comparator;
import java.util.List;

public class BubbleSortWithComparator {

    public static <T> void bubbleSort(List<T> list, Comparator<? super T> comparator) {
        int n=list.size();
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - 1 - i; j++) {
                T left = list.get(j);
                T right = list.get(j+1);

                if (comparator.compare(left, right) > 0) {
                    list.set(j, right);
                    list.set(j + 1, left);
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
    }
}
