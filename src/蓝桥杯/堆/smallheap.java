package 蓝桥杯.堆;

import java.util.Arrays;
import java.util.PriorityQueue;

public class smallheap {
    public static void heapify(int[] arr,int i,int heapsize){
        int left=i*2+1;
        while(left<heapsize){
            int min=left+1<heapsize&&arr[left]>arr[left+1]?left+1:left;
            min=arr[min]<arr[i]?min:i;
            if (min==i){
                break;
            }
            swap(arr,i,min);
            i=min;
            left=i*2+1;
        }
    }
    public static void makeheap(int[] arr){
        int heapsize=arr.length;
        for (int i=arr.length/2-1;i>=0;i--){
            heapify(arr,i,heapsize);
        }
    }
    public static void heapsort(int[] arr){
        makeheap(arr);
        int heapsize=arr.length;
        for (int i=arr.length-1;i>0;i--){
            swap(arr,i,0);
            heapsize--;
            heapify(arr,0,heapsize);
        }
    }
    static void main() {
        int[] arr={66,33,22, 13, 55, 66};
        heapsort(arr);
        System.out.println(Arrays.toString(arr));
    }
    public static void swap(int[] arr,int i,int target){
        int temp=arr[i];
        arr[i]=arr[target];
        arr[target]=temp;
    }
}