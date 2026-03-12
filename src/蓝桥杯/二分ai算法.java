package 蓝桥杯;

import java.util.Arrays;
import java.util.Scanner;

public class 二分ai算法 {
    public static void main(String[] args) {
        int n;
        System.out.println("请输入数组个数");
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < arr.length; i++) {
            System.out.println("请输入第" + (i + 1) + "数");
            arr[i] = sc.nextInt();
        }
        Arrays.sort(arr); // 对数组排序
        System.out.println("数组的数为" + Arrays.toString(arr));
        System.out.println("请输入你想找寻的数");
        int target = sc.nextInt();
        int result = findFirstPosition(arr, target);
        if (result == -1) {
            System.out.println("没找到这个数");
        } else {
            System.out.println("这个数最小位为第" + (result + 1) + "位");
        }
    }

    /**
     * 查找目标值在有序数组中的最小位次
     *
     * @param arr   输入的有序数组
     * @param target 目标值
     * @return 目标值的最小位次（从0开始计数），如果未找到则返回-1
     */
    public static int findFirstPosition(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;
        int result = -1; // 记录目标值的最小位次

        while (left <= right) {
            int mid = left + ((right - left) >> 1); // 防止溢出的写法
            if (arr[mid] == target) {
                result = mid; // 找到目标值，记录当前位置
                right = mid - 1; // 继续向左搜索更小的位置
            } else if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return result;
    }
}
