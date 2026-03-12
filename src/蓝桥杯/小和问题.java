package 蓝桥杯;

import java.util.Arrays;

public class 小和问题 {
    public static void main(String[] args) {
        int[] arr={5,1,8,3,9,2};
        long start=System.nanoTime();
        System.out.println(process(arr,0,arr.length-1));
        long end=System.nanoTime();
        System.out.println(Arrays.toString(arr));
        System.out.println(end-start);
    }

    public static int process(int[] arr,int l,int r) {
        int mid=l+((r-l)>>1);
        if (l==r){
            return 0;
        }
        int lsum=process(arr,l,mid);
        int rsum=process(arr,mid+1,r);
        int msum=merge(arr,l,r);
        return lsum+rsum+msum;
    }
    public static int merge(int[] arr,int l,int r){
        int p1=l;
        int s=0;
        int mid=l+((r-l)>>1);
        int p2=mid+1;
        int number=0;
        int[] h=new int[r-l+1];
        while(p1<=mid&&p2<=r){
            if (arr[p1]<arr[p2]){
                s+=arr[p1]*(r-p2+1);
                h[number++]=arr[p1++];
            }else {
                h[number++]=arr[p2++];
            }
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
        return s;
    }
}