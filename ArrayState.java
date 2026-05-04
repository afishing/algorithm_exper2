package algorithm_exper2;

public class ArrayState {
    public static int checkArrayState(int[] array) {
        boolean ascending = true;
        boolean descending = true;
        boolean ascThenDesc = true;
        boolean descThenAsc = true;

        for (int i = 1; i < array.length; i++) {
            if (array[i] < array[i - 1]) {
                ascending = false;
            }
            if (array[i] > array[i - 1]) {
                descending = false;
            }
        }

        if (ascending) return 1;
        if (descending) return 2;

        int peak = 0;
        for (int i = 1; i < array.length; i++) {
            if (array[i] > array[i - 1]) {
                peak = i;
            } else {
                break;
            }
        }
        for (int i = peak + 1; i < array.length; i++) {
            if (array[i] >= array[i - 1]) {
                ascThenDesc = false;
                break;
            }
        }

        int trough = 0;
        for (int i = 1; i < array.length; i++) {
            if (array[i] < array[i - 1]) {
                trough = i;
            } else {
                break;
            }
        }
        for (int i = trough + 1; i < array.length; i++) {
            if (array[i] <= array[i - 1]) {
                descThenAsc = false;
                break;
            }
        }

        if (ascThenDesc) return 3;
        if (descThenAsc) return 4;
        return 0;
    }
}