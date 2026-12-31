package algorithm_exper2;

import java.io.OutputStream;
import java.io.PrintStream;
import java.util.Arrays;
import java.util.Scanner;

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

    private static void checkGeneration() {
        for (int n : new int[]{0, 1, 999, 1000}) {
            int[] data = ArrayGenerator.generateArray(n, true);
            if (data.length != n) throw new AssertionError("Wrong length: " + n);
            boolean[] seen = new boolean[1000];
            for (int value : data) {
                if (value < 0 || value >= seen.length || seen[value]) {
                    throw new AssertionError("Invalid random value: " + value);
                }
                seen[value] = true;
            }
        }
        for (int n : new int[]{-1, 1001, Integer.MAX_VALUE}) {
            try {
                ArrayGenerator.generateArray(n, true);
                throw new AssertionError("Accepted invalid length: " + n);
            } catch (IllegalArgumentException expected) {
                // 在分配数组和抽取随机数前拒绝无效长度。
            }
        }
        // 手动输入不受随机范围限制，重复值需重新读取，菜单输入仍可用。
        StringBuilder input = new StringBuilder("0 ");
        for (int i = 0; i <= 1000; i++) input.append(i).append(' ');
        try (Scanner scanner = new Scanner(input.append("-1").toString())) {
            int[] manual = ArrayGenerator.generateArray(1001, false, scanner);
            for (int i = 0; i <= 1000; i++) {
                if (manual[i] != i) throw new AssertionError("Wrong input at " + i);
            }
            if (scanner.nextInt() != -1) throw new AssertionError("Menu input lost");
        }
    }

    private static void checkComparison() {
        int[][] samples = {{}, {3}, {9, 2, 4, 1, 7}, {4, 4, 4},
                {Integer.MAX_VALUE, -1, 0, Integer.MIN_VALUE}};
        for (int[] array : samples) {
            int[] before = array.clone();
            int[] sorted = array.clone();
            Arrays.sort(sorted);
            for (int target : new int[]{Integer.MIN_VALUE, -1, 0, 3, 4, 8, 9, Integer.MAX_VALUE}) {
                SearchComparison.Result[] rows = SearchComparison.compare(array, target);
                if (rows.length != 4) throw new AssertionError("Missing comparisons");
                for (SearchComparison.Result row : rows) {
                    if (Arrays.binarySearch(sorted, target) < 0 ? row.index != -1 :
                            row.index < 0 || row.index >= sorted.length || sorted[row.index] != target) {
                        throw new AssertionError("Invalid comparison result for " + target);
                    }
                    if (row.rounds < 0 || row.rounds > array.length) throw new AssertionError("Bad round count");
                }
                String report = SearchComparison.report(array, target);
                if (!Arrays.equals(array, before)) throw new AssertionError("Original input changed");
                for (String name : new String[]{"顺序", "二分", "三分", "插值"}) {
                    if (!report.contains(name)) throw new AssertionError("Missing " + name);
                }
            }
        }
        SearchComparison.Result[] rows = SearchComparison.compare(samples[2], 9);
        if (rows[0].rounds != 5 || rows[1].rounds != 3 || rows[2].rounds != 2 || rows[3].rounds != 1) {
            throw new AssertionError("Unexpected rounds for target 9");
        }
    }

    public static void main(String[] args) {
        PrintStream console = System.out;
        // 批量测试时不逐项打印算法的比较次数。
        try (PrintStream quiet = new PrintStream(new OutputStream() {
            public void write(int value) {}
        })) {
            System.setOut(quiet);
            checkGeneration();
            checkComparison();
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
