package algorithm_exper2;

import algorithm_exper2.SearchComparison.Result;

public class SequentialSearch {
    // 顺序查找
    public static int sequentialSearch(int[] array, int target) {
        return measureSequential(array, target).printIndex();
    }

    static Result measureSequential(int[] array, int target) {
        int comparisons = 0;
        for (int i = 0; i < array.length; i++) {
            comparisons++;
            if (array[i] == target) {
                return new Result(i, comparisons);
            }
        }
        return new Result(-1, comparisons);
    }
}