package 蓝桥杯;

import java.util.Arrays;
import java.util.Scanner;

public class 二分算法 {
    public static void main(String[] args){
        int n;
        System.out.println("请输入数组个数");
        Scanner sc= new Scanner(System.in);
        n=sc.nextInt();
        int arr[]=new int [n];
        for(int i=0;i<arr.length;i++){
            System.out.println("请输入第"+(i+1)+"数");
            arr[i]=sc.nextInt();
        }
        Arrays.sort(arr);
        System.out.println("数组的数为"+Arrays.toString(arr));
        System.out.println("请输入你想找寻的数");
        int j=sc.nextInt();
        int r=arr.length-1;
        if(二分算法(arr,r,j)==-1){
            System.out.println("没找到这个数");
        }
        else {
            System.out.println("这个数的位置是"+(二分算法(arr,r,j)+1)+"位");
        }

    }
    public static int 二分算法(int[] arr,int r,int j){
        int l=0;
        int target=-1;
        while(l<=r){
            int mid=l+((r-l)>>1);
            if (arr[mid]==j){
                target=mid;
                return target;
            }
            else if (arr[mid]<j){
                l=mid+1;
            }else {
                r=mid-1;
            }
        }
        return target;
    }
}
