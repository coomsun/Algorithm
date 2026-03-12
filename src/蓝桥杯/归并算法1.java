package 蓝桥杯;

import java.util.Arrays;

public class 归并算法1 {
    public static void main(String[] args) {
        int[] arr={7,5,6,4};
        long start=System.nanoTime();
        process(arr,0,3);
        long end=System.nanoTime();
        System.out.println(Arrays.toString(arr));
        System.out.println(end-start);
    }

    public static void process(int[] arr,int l,int r) {
        int mid=l+((r-l)>>1);
        if (l==r){
            return;
        }
        process(arr,l,mid);
        process(arr,mid+1,r);
        merge(arr,l,r);
    }
    public static void merge(int[] arr,int l,int r){
        int p1=l;
        int mid=l+((r-l)>>1);
        int p2=mid+1;
        int number=0;
        int[] h=new int[r-l+1];
        while(p1<=mid&&p2<=r){
            h[number++]=arr[p1]<=arr[p2]?arr[p1++]:arr[p2++];
        }
        while(p1<=mid){
            h[number++]=arr[p1++];
        }
        while(p2<=r){
            h[number++]=arr[p2++];
        }
        for (int i=0;i< h.length;i++){
            arr[l+i]=h[i];
        }
    }
}
