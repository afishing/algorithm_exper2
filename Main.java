package algorithm_exper2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] array = null;

        while (true) {
            System.out.println("请选择操作：");
            System.out.println("1. 输入或生成整数数组");
            System.out.println("2. 判断数组排序状态");
            System.out.println("3. 顺序检索");
            System.out.println("4. 多种查找方法");
            System.out.println("5. 查找最大值或最小值");
            System.out.println("6. 查找第k个最小元素");
            System.out.println("7. 对比四种查找算法");
            System.out.println("0. 退出");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("请输入数组长度：");
                    int n = scanner.nextInt();
                    System.out.println("选择生成方式：1. 随机生成 2. 手动输入");
                    int genChoice = scanner.nextInt();
                    try {
                        array = ArrayGenerator.generateArray(n, genChoice == 1, scanner);
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                        break;
                    }
                    System.out.println("生成的数组：");
                    for (int num : array) {
                        System.out.print(num + " ");
                    }
                    System.out.println();
                    break;
                case 2:
                    if (array == null) {
                        System.out.println("请先生成数组。");
                    } else {
                        int state = ArrayState.checkArrayState(array);
                        System.out.println("数组排序状态：" + state);
                    }
                    break;
                case 3:
                    if (array == null) {
                        System.out.println("请先生成数组。");
                    } else {
                        System.out.println("请输入要查找的元素：");
                        int target = scanner.nextInt();
                        int index = SequentialSearch.sequentialSearch(array, target);
                        System.out.println("元素位置：" + index);
                    }
                    break;
                case 4:
                    if (array == null) {
                        System.out.println("请先生成数组。");
                    } else {
                        System.out.println("请输入要查找的元素：");
                        int target = scanner.nextInt();
                        System.out.println("选择查找方法：1. 顺序查找 2. 二分查找 3. 三分查找 4. 插值查找");
                        int searchChoice = scanner.nextInt();
                        int index = -1;
                        switch (searchChoice) {
                            case 1:
                                index = SequentialSearch.sequentialSearch(array, target);
                                break;
                            case 2:
                                index = SearchAlgorithms.binarySearch(array, target);
                                break;
                            case 3:
                                index = SearchAlgorithms.ternarySearch(array, target);
                                break;
                            case 4:
                                index = SearchAlgorithms.interpolationSearch(array, target);
                                break;
                            default:
                                System.out.println("无效选择。");
                        }
                        System.out.println("元素位置：" + index);
                    }
                    break;
                case 5:
                    if (array == null) {
                        System.out.println("请先生成数组。");
                    } else {
                        System.out.println("选择查找方法：1. 二分查找 2. 三分查找");
                        int peakChoice = scanner.nextInt();
                        int peakIndex = -1;
                        switch (peakChoice) {
                            case 1:
                                peakIndex = PeakFinding.findPeak(array);
                                break;
                            case 2:
                                peakIndex = PeakFinding.findTernaryPeak(array);
                                break;
                            default:
                                System.out.println("无效选择。");
                        }
                        System.out.println("峰值位置：" + peakIndex);
                    }
                    break;
                case 6:
                    if (array == null) {
                        System.out.println("请先生成数组。");
                    } else {
                        System.out.println("请输入k值：");
                        int k = scanner.nextInt();
                        System.out.println("选择查找方法：1. 蛮力法 2. 预排序 3. 快速选择");
                        int kthChoice = scanner.nextInt();
                        int kthElement = -1;
                        switch (kthChoice) {
                            case 1:
                                kthElement = KthSmallestElement.bruteForceKthSmallest(array, k);
                                break;
                            case 2:
                                kthElement = KthSmallestElement.sortedKthSmallest(array, k);
                                break;
                            case 3:
                                kthElement = KthSmallestElement.quickSelectKthSmallest(array, k);
                                break;
                            default:
                                System.out.println("无效选择。");
                        }
                        System.out.println("第" + k + "个最小元素：" + kthElement);
                    }
                    break;
                case 7:
                    if (array == null) {
                        System.out.println("请先生成数组。");
                    } else {
                        System.out.println("请输入要对比查找的元素：");
                        System.out.print(SearchComparison.report(array, scanner.nextInt()));
                    }
                    break;
                case 0:
                    System.exit(0);
                default:
                    System.out.println("无效选择，请重新输入。");
            }
        }
    }
}
