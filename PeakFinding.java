package algorithm_exper2;

public class PeakFinding {
    public static int findPeak(int[] array) {
        return findPeak(array, 0, array.length - 1, 0);
    }

    private static int findPeak(int[] array, int left, int right, int comparisons) {
        if (left > right) {
            System.out.println("比较次数：" + comparisons);
            return -1;
        }
        if (left == right) {
            System.out.println("比较次数：" + comparisons);
            return left;
        }
        comparisons++;
        int mid = left + (right - left) / 2;
        if (array[mid] < array[mid + 1]) {
            return findPeak(array, mid + 1, right, comparisons);
        } else {
            return findPeak(array, left, mid, comparisons);
        }
    }

    public static int findTernaryPeak(int[] array) {
        return findTernaryPeak(array, 0, array.length - 1, 0);
    }

    private static int findTernaryPeak(int[] array, int left, int right, int comparisons) {
        if (left > right) {
            System.out.println("比较次数：" + comparisons);
            return -1;
        }
        if (left == right) {
            System.out.println("比较次数：" + comparisons);
            return left;
        }
        comparisons++;
        int mid1 = left + (right - left) / 3;
        int mid2 = right - (right - left) / 3;
        // 从两个分点向区间内部比较。短数组中 mid2 可能等于 right。
        if (array[mid1] >= array[mid1 + 1]) {
            return findTernaryPeak(array, left, mid1, comparisons);
        }
        comparisons++;
        if (array[mid2] >= array[mid2 - 1]) {
            return findTernaryPeak(array, mid2, right, comparisons);
        }
        return findTernaryPeak(array, mid1 + 1, mid2 - 1, comparisons);
    }
}