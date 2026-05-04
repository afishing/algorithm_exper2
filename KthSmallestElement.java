package algorithm_exper2;

import java.util.Arrays;

public class KthSmallestElement {
    public static int bruteForceKthSmallest(int[] array, int k) {
        int comparisons = 0;
        for (int i = 0; i < array.length; i++) {
            int count = 0;
            for (int j = 0; j < array.length; j++) {
                comparisons++;
                if (array[j] < array[i]) {
                    count++;
                }
            }
            if (count == k - 1) {
                System.out.println("比较次数：" + comparisons);
                return array[i];
            }
        }
        System.out.println("比较次数：" + comparisons);
        return -1;
    }

    public static int sortedKthSmallest(int[] array, int k) {
        int comparisons = 0;
        Arrays.sort(array);
        comparisons += array.length * Math.log(array.length);
        System.out.println("比较次数：" + comparisons);
        return array[k - 1];
    }

    public static int quickSelectKthSmallest(int[] array, int k) {
        return quickSelect(array, 0, array.length - 1, k - 1, 0);
    }

    private static int quickSelect(int[] array, int left, int right, int k, int comparisons) {
        if (left == right) {
            System.out.println("比较次数：" + comparisons);
            return array[left];
        }
        int pivotIndex = partition(array, left, right, comparisons);
        comparisons += right - left;
        if (k == pivotIndex) {
            System.out.println("比较次数：" + comparisons);
            return array[k];
        } else if (k < pivotIndex) {
            return quickSelect(array, left, pivotIndex - 1, k, comparisons);
        } else {
            return quickSelect(array, pivotIndex + 1, right, k, comparisons);
        }
    }

    private static int partition(int[] array, int left, int right, int comparisons) {
        int pivot = array[right];
        int i = left;
        for (int j = left; j < right; j++) {
            comparisons++;
            if (array[j] < pivot) {
                int temp = array[i];
                array[i] = array[j];
                array[j] = temp;
                i++;
            }
        }
        int temp = array[i];
        array[i] = array[right];
        array[right] = temp;
        return i;
    }
}