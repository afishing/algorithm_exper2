package algorithm_exper2;

import java.util.Arrays;

public final class SearchComparison {
    private SearchComparison() {}

    static final class Result {
        final int index;
        final int rounds;

        Result(int index, int rounds) {
            this.index = index;
            this.rounds = rounds;
        }

        // 保留原有单项查找的控制台输出和返回值。
        int printIndex() {
            System.out.println("比较次数：" + rounds);
            return index;
        }
    }

    static Result[] compare(int[] array, int target) {
        int[] sorted = array.clone();
        Arrays.sort(sorted);
        return new Result[]{
            SequentialSearch.measureSequential(sorted, target),
            SearchAlgorithms.measureBinary(sorted, target),
            SearchAlgorithms.measureTernary(sorted, target),
            SearchAlgorithms.measureInterpolation(sorted, target)
        };
    }

    /** 在同一份升序副本上比较四种算法，不改变用户的原数组。 */
    public static String report(int[] array, int target) {
        Result[] results = compare(array, target);
        int original = SequentialSearch.measureSequential(array, target).index;
        String[] names = {"顺序", "二分", "三分", "插值"};
        int max = 0;
        for (Result result : results) max = Math.max(max, result.rounds);

        StringBuilder text = new StringBuilder();
        text.append("目标值 ").append(target).append("    原数组下标 ").append(original)
                .append("    元素数 ").append(array.length).append('\n');
        text.append("算法    升序下标    查找轮次    相对轮次\n");
        for (int i = 0; i < results.length; i++) {
            Result row = results[i];
            text.append(String.format("%s    %8d    %8d    ", names[i], row.index, row.rounds));
            int width = max == 0 ? 0 : (int) Math.ceil(20.0 * row.rounds / max);
            for (int j = 0; j < width; j++) text.append('#');
            text.append('\n');
        }
        return text.append("下标从 0 开始，-1 表示未找到。轮次按循环或递归检查次数统计，不含排序。\n")
                .append("每轮检查的元素数可能不同，条形仅表示轮次。\n").toString();
    }
}
