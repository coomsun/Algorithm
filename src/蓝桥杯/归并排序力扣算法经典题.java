package 蓝桥杯;

import java.util.Arrays;

public class 归并排序力扣算法经典题 {
    static void main() {
        int []arr={3,2,1,4};
        int[] p=sortArray(arr);
        System.out.println(Arrays.toString(p));
    }
    public static int[] sortArray(int[] arr){
        if (arr==null||arr.length<2){
            return arr;
        }
        sort(arr,0,arr.length-1);
        return arr;
    }
    public static void sort(int[] arr,int l,int r){
        if (l>=r){
            return ;
        }
        int mid=l+((r-l)>>1);
        sort(arr,l,mid);
        sort(arr,mid+1,r);
        merge(arr,l,r,mid);
    }
    public static void merge(int[] arr,int l,int r,int mid){
        int[] p=new int[r-l+1];
        int s1=l,s2=mid+1,i=0;
        while(s1<=mid&&s2<=r){
            p[i++]=arr[s1]<=arr[s2]?arr[s1++]:arr[s2++];
        }
        while (s1<=mid){
            p[i++]=arr[s1++];
        }
        while(s2<=r){
            p[i++]=arr[s2++];
        }
        for (i=0;i<p.length;i++){
            arr[l+i]=p[i];
        }
    }
}
