package algorithm_exper2;

import java.io.OutputStream;
import java.io.PrintStream;
import java.util.Arrays;

public class SearchRegressionTest {
    private static void checkPeak(int[] array, int index) {
        if (array.length == 0 ? index != -1 :
                index < 0 || index >= array.length ||
                (index > 0 && array[index] < array[index - 1]) ||
                (index + 1 < array.length && array[index] < array[index + 1])) {
            throw new AssertionError(Arrays.toString(array) + " -> " + index);
        }
    }

    private static void checkPeaks(int[] array, int i) {
        if (i == array.length) {
            checkPeak(array, PeakFinding.findPeak(array));
            checkPeak(array, PeakFinding.findTernaryPeak(array));
            return;
        }
        for (int value = -1; value <= 1; value++) {
            array[i] = value;
            checkPeaks(array, i + 1);
        }
    }

    private static void checkSearch(int[] sorted) {
        for (int target : new int[]{Integer.MIN_VALUE, -1, 0, 1, 7, Integer.MAX_VALUE}) {
            int index = SearchAlgorithms.interpolationSearch(sorted, target);
            if (Arrays.binarySearch(sorted, target) < 0 ? index != -1 :
                    index < 0 || index >= sorted.length || sorted[index] != target) {
                throw new AssertionError(Arrays.toString(sorted) + ", target=" + target + " -> " + index);
            }
        }
    }

    public static void main(String[] args) {
        PrintStream console = System.out;
        // 批量测试时不逐项打印算法的比较次数。
        try (PrintStream quiet = new PrintStream(new OutputStream() {
            public void write(int value) {}
        })) {
            System.setOut(quiet);
            for (int length = 0; length <= 8; length++) {
                checkPeaks(new int[length], 0);
            }
            checkSearch(new int[0]);
            checkSearch(new int[]{7});
            checkSearch(new int[]{7, 7, 7});
            checkSearch(new int[]{Integer.MIN_VALUE, -1, 0, 1, Integer.MAX_VALUE});
            checkSearch(new int[]{0, 1, 7, Integer.MAX_VALUE});
        } finally {
            System.setOut(console);
        }
        System.out.println("Search regression tests passed.");
    }
}
