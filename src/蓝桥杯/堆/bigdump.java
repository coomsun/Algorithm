package 蓝桥杯.堆;

import java.util.Arrays;
import java.util.Scanner;

public class bigdump {
    public static void heapInsert(int[]arr,int i){
        while(arr[i]>arr[(i-1)/2]){
            swap(arr,i,(i-1)/2);
            i=(i-1)/2;
        }
    }
    public static void swap(int[]arr,int i, int r){
        int temp=arr[i];
        arr[i]=arr[r];
        arr[r]=temp;
    }

    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.println("请输入数组个数");
        int n=sc.nextInt();
        int i=0;
        int[] arr=new int[n];
        while(i<arr.length){
            System.out.println("请输入第"+(i+1)+"数");
            arr[i]=sc.nextInt();
            heapInsert(arr,i);
            i++;
        }
        System.out.println("排序后的数组为"+ Arrays.toString(arr));
    }
}