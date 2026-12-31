package algorithm_exper2;

import algorithm_exper2.SearchComparison.Result;

public class SearchAlgorithms {
    //二分搜索
    public static int binarySearch(int[] array, int target) {
        return measureBinary(array, target).printIndex();
    }

    static Result measureBinary(int[] array, int target) {
        int left = 0, right = array.length - 1;
        int comparisons = 0;
        while (left <= right) {
            comparisons++;
            int mid = left + (right - left) / 2;
            if (array[mid] == target) {
                return new Result(mid, comparisons);
            }
            if (array[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return new Result(-1, comparisons);
    }

    public static int ternarySearch(int[] array, int target) {
        return measureTernary(array, target).printIndex();
    }

    static Result measureTernary(int[] array, int target) {
        return ternarySearch(array, target, 0, array.length - 1, 0);
    }

    //三分搜索
    private static Result ternarySearch(int[] array, int target, int left, int right, int comparisons) {
        if (left > right) {
            return new Result(-1, comparisons);
        }
        comparisons++;
        int mid1 = left + (right - left) / 3;
        int mid2 = right - (right - left) / 3;
        if (array[mid1] == target) {
            return new Result(mid1, comparisons);
        }
        if (array[mid2] == target) {
            return new Result(mid2, comparisons);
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
        return measureInterpolation(array, target).printIndex();
    }

    static Result measureInterpolation(int[] array, int target) {
        int left = 0, right = array.length - 1;
        int comparisons = 0;
        while (left <= right && target >= array[left] && target <= array[right]) {
            comparisons++;
            if (array[left] == array[right]) {
                // 循环条件已保证目标值等于两个端点。
                return new Result(left, comparisons);
            }
            // 在减法前扩展为 long，避免跨越整个 int 范围时溢出。
            long span = (long) array[right] - array[left];
            long offset = (long) target - array[left];
            int pos = left + (int) (offset * (right - left) / span);
            if (array[pos] == target) {
                return new Result(pos, comparisons);
            }
            if (array[pos] < target) {
                left = pos + 1;
            } else {
                right = pos - 1;
            }
        }
        return new Result(-1, comparisons);
    }
}