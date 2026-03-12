package 蓝桥杯;

import java.util.Arrays;

public class test1 {
    public static void main(String[] args) {
        int[] arr={0,3,2,1};
        System.out.println("排序前的数组为"+ Arrays.toString(arr));
        quicklysort2(arr,0,arr.length-1);
        System.out.println("排序后的数组为"+Arrays.toString(arr));
    }
    public static void quicklysort2(int[] arr,int l, int r){
        if (l<r) {
            swap(arr, r, l + (int) (Math.random() * (r - l + 1)));
            int[] p = process2(arr, l, r);
            quicklysort2(arr, l, p[0] - 1);
            quicklysort2(arr, p[1] + 1, r);
        }else {
            return;
        }
    }
    public static int[] process2(int[]arr,int l,int r){
        int s=l-1,i=l,e=r,target=arr[r];
        while(i<e){
            if (arr[i]<target){
                swap(arr,i++,++s);
            } else if (arr[i]==target) {
                i++;
            }else {
                swap(arr,i,--e);
            }
        }
        int[] p={s+1,e};
        return p;
    }
    public static void swap(int [] arr,int i,int r){
        int temp=arr[i];
        arr[i]=arr[r];
        arr[r]=temp;
    }
}
