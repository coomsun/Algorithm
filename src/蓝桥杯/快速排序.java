package 蓝桥杯;

import java.util.Arrays;

import static 蓝桥杯.插入排序.swap;

public class 快速排序 {
    public static void main(String[] args) {
        int[] arr = {0,3,2,1};
        System.out.print("排序前:");
        System.out.print(Arrays.toString(arr));

        quicklysort(arr, 0, arr.length - 1);
        System.out.println("");
        System.out.print("排序后:");
        System.out.print(Arrays.toString(arr));

    }
    public static void quicklysort(int[] arr,int l,int r){
        if (l<r) {
            swap(arr, l + (int) (Math.random() * (r - l + 1)), r);
            int[] p = process(arr, l, r);
            quicklysort(arr, l, p[0] - 1);
            quicklysort(arr, p[1] + 1, r);
        }else {
            return;
        }

    }
    public static int[] process(int[] arr,int l,int r){
        int s=l-1,e=r,target=arr[r],i=l;
        while(i<e){
            if (arr[i]<target){
                swap(arr,i++,++s);
            } else if (arr[i]==target) {
                i++;
            }else if (arr[i]>target){
                swap(arr,i,--e);
            }
        }
        swap(arr,i,r);
        int[] p={s+1,e};
        return p;
    }
}
