package 蓝桥杯;

import java.util.Arrays;

public class 快速排序ai算法 {
    public static void main(String[] args) {
        int[] arr = {64, 34, 25, 12, 22, 11, 90};
        System.out.print("排序前:");
        System.out.println(Arrays.toString(arr));

        quicklysort(arr, 0, arr.length - 1);
        System.out.print("排序后:");
        System.out.println(Arrays.toString(arr));
    }

    public static void quicklysort(int[] arr, int l, int r) {
        if (l >= r) return;

        // 随机选择基准值并与最后一个元素交换
        int pivotIndex = l + (int) (Math.random() * (r - l + 1));
        swap(arr, pivotIndex, r);

        int[] bounds = partition(arr, l, r);
        quicklysort(arr, l, bounds[0] - 1);  // 小于区域
        quicklysort(arr, bounds[1] + 1, r);  // 大于区域
    }

    // 三路快排分区逻辑
    public static int[] partition(int[] arr, int l, int r) {
        int target = arr[r];
        int less = l - 1;   // 小于区域右边界
        int more = r;       // 大于区域左边界
        int i = l;

        while (i < more) {
            if (arr[i] < target) {
                swap(arr, ++less, i++);
            } else if (arr[i] > target) {
                swap(arr, --more, i);
            } else {
                i++;
            }
        }
        swap(arr, more, r);  // 将基准值放到正确位置
        return new int[]{less + 1, more};  // 返回等于区域的左右边界
    }

    // 交换两个元素
    public static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}

