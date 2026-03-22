package 蓝桥杯;

import java.util.Arrays;

public class 基数排序 {
    public static void radixSort(int[] arr){
        if (arr==null||arr.length<2){
            return;
        }
        radixSort(arr,0,arr.length-1,maxbits(arr,0,arr.length-1));
    }
    public static void radixSort(int[] arr,int l,int r,int digit){
        final int i=10;
        for (int j=1;j<=digit;j++){
            int[] b=new int[i];
            int[] c=new int[r-l+1];
            for (int m=l;m<=r;m++){
                int number=arr[m]%(int)(Math.pow(10,j));
                b[number]++;
            }
            for(int k=1;k<10;k++){
                b[k]=b[k]+b[k-1];
            }
            for (int m=r;m>=l;m--){
                c[--b[arr[m]%(int)(Math.pow(10,j))]]=arr[m];
            }
            for (int m=0;m<r-l+1;m++){
                arr[l+m]=c[m];
            }
        }
    }
    public static int maxbits(int[] arr,int l,int r){
        int max=0;
        for (int i=l;i<=r;i++){
            if (arr[i]>max){
                max=arr[i];
            }
        }
        int digit=(max+"").length();
        return digit;
    }

    static void main() {
        int[] arr={2,4,5,3,1};
        radixSort(arr);
        System.out.println(Arrays.toString(arr));
    }
}
