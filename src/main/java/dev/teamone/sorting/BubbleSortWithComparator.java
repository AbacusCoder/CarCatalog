package dev.teamone.sorting;
import java.util.Comparator;
import java.util.List;
import dev.teamone.core.AppModel;
import dev.teamone.core.Car;

public class BubbleSortWithComparator {
    private final AppModel appModel;

    public BubbleSortWithComparator(AppModel appModel) {
        this.appModel = appModel;
    }


    public static <Car> void BubbleSort(List<Car> list, Comparator<? super Car> comparator) {
        int n=list.size();
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - 1 - i; j++) {
                Car left = list.get(j);
                Car right = list.get(j+1);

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
