package 蓝桥杯;

import java.util.Arrays;
import java.util.Scanner;

public class 荷兰国旗 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int [] arr=new int[n];
        for (int i=0;i<n;i++){
            arr[i]= sc.nextInt();
        }
        process(arr,1);
        System.out.println(Arrays.toString(arr));
    }

    public static void process(int[] arr, int target) {
        int l = 0, r = arr.length - 1, i = 0,temp;
        while (i <=r) {
            if (arr[i]<target){
                temp=arr[l];
                arr[l]=arr[i];
                arr[i]=temp;
                l++;
                i++;
            } else if (arr[i]>target) {
                temp=arr[r];
                arr[r]=arr[i];
                arr[i]=temp;
                r--;
            } else if (arr[i]==target) {
                i++;
            }
        }
    }
}
