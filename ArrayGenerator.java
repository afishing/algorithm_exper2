package algorithm_exper2;

import java.util.HashSet;
import java.util.Random;
import java.util.Scanner;
import java.util.Set;

public class ArrayGenerator {
    private static final int RANDOM_RANGE = 1000;

    public static int[] generateArray(int n, boolean random) {
        return generateArray(n, random, new Scanner(System.in));
    }

    static int[] generateArray(int n, boolean random, Scanner scanner) {
        if (n < 0) {
            throw new IllegalArgumentException("数组长度不能为负数。");
        }
        if (random && n > RANDOM_RANGE) {
            throw new IllegalArgumentException("随机生成最多支持 " + RANDOM_RANGE + " 个不重复的整数，请缩短数组或改用手动输入。");
        }
        int[] array = new int[n];
        if (random) {
            // 部分 Fisher-Yates 洗牌：每次只从未选中的数里抽取，不需要反复重试。
            int[] pool = new int[RANDOM_RANGE];
            for (int i = 0; i < pool.length; i++) {
                pool[i] = i;
            }
            Random rand = new Random();
            for (int i = 0; i < n; i++) {
                int remaining = pool.length - i;
                int index = rand.nextInt(remaining);
                array[i] = pool[index];
                pool[index] = pool[remaining - 1];
            }
            return array;
        }

        Set<Integer> set = new HashSet<>();
        for (int i = 0; i < n; i++) {
            System.out.println("请输入第" + (i + 1) + "个元素：");
            int num = scanner.nextInt();
            while (!set.add(num)) {
                System.out.println("元素重复，请重新输入：");
                num = scanner.nextInt();
            }
            array[i] = num;
        }
        return array;
    }
}
