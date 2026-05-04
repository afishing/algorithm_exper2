package algorithm_exper2;

public class SequentialSearch {
    // 顺序查找
    public static int sequentialSearch(int[] array, int target) {
        int comparisons = 0;
        for (int i = 0; i < array.length; i++) {
            comparisons++;
            if (array[i] == target) {
                System.out.println("比较次数：" + comparisons);
                return i;
            }
        }
        System.out.println("比较次数：" + comparisons);
        return -1;
    }
}