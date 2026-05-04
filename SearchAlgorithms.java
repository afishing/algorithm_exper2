package algorithm_exper2;

public class SearchAlgorithms {
    //二分搜索
    public static int binarySearch(int[] array, int target) {
        int left = 0, right = array.length - 1;
        int comparisons = 0;
        while (left <= right) {
            comparisons++;
            int mid = left + (right - left) / 2;
            if (array[mid] == target) {
                System.out.println("比较次数：" + comparisons);
                return mid;
            }
            if (array[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        System.out.println("比较次数：" + comparisons);
        return -1;
    }
    //

    public static int ternarySearch(int[] array, int target) {
        return ternarySearch(array, target, 0, array.length - 1, 0);
    }

    //三分搜索
    private static int ternarySearch(int[] array, int target, int left, int right, int comparisons) {
        if (left > right) {
            System.out.println("比较次数：" + comparisons);
            return -1;
        }
        comparisons++;
        int mid1 = left + (right - left) / 3;
        int mid2 = right - (right - left) / 3;
        if (array[mid1] == target) {
            System.out.println("比较次数：" + comparisons);
            return mid1;
        }
        if (array[mid2] == target) {
            System.out.println("比较次数：" + comparisons);
            return mid2;
        }
        if (target < array[mid1]) {
            return ternarySearch(array, target, left, mid1 - 1, comparisons);
        } else if (target > array[mid2]) {
            return ternarySearch(array, target, mid2 + 1, right, comparisons);
        } else {
            return ternarySearch(array, target, mid1 + 1, mid2 - 1, comparisons);
        }
    }

    //插值搜索
    public static int interpolationSearch(int[] array, int target) {
        int left = 0, right = array.length - 1;
        int comparisons = 0;
        while (left <= right && target >= array[left] && target <= array[right]) {
            comparisons++;
            if (left == right) {
                if (array[left] == target) {
                    System.out.println("比较次数：" + comparisons);
                    return left;
                }
                System.out.println("比较次数：" + comparisons);
                return -1;
            }
            int pos = left + ((target - array[left]) * (right - left)) / (array[right] - array[left]);
            if (array[pos] == target) {
                System.out.println("比较次数：" + comparisons);
                return pos;
            }
            if (array[pos] < target) {
                left = pos + 1;
            } else {
                right = pos - 1;
            }
        }
        System.out.println("比较次数：" + comparisons);
        return -1;
    }
}