package algorithm_exper2;

import java.util.HashSet;
import java.util.Random;
import java.util.Scanner;
import java.util.Set;

public class ArrayGenerator {
    public static int[] generateArray(int n, boolean random) {
        int[] array = new int[n];
        Set<Integer> set = new HashSet<>();
        Random rand = new Random();
        Scanner scanner = new Scanner(System.in);

        for (int i = 0; i < n; i++) {
            int num;
            if (random) {
                do {
                    num = rand.nextInt(1000); // 生成0到999之间的随机数
                } while (set.contains(num));
            } else {
                System.out.println("请输入第" + (i + 1) + "个元素：");
                num = scanner.nextInt();
                while (set.contains(num)) {
                    System.out.println("元素重复，请重新输入：");
                    num = scanner.nextInt();
                }
            }
            array[i] = num;
            set.add(num);
        }
        return array;
    }
}
