package 蓝桥杯;

import java.util.Arrays;

public class 法国国旗 {
    public static void main(String[] args) {
        int[] nums1={2,1,0,2,0,1,1,0,2};
        progress(nums1,1);
        System.out.println(Arrays.toString(nums1));
    }
    public static void progress(int[] arr,int target){
        int l=0,i=0,temp;
        while (i<=arr.length-1){
            if (arr[i]<=target){
                temp=arr[i];
                arr[i]=arr[l];
                arr[l]=temp;
                l++;
            }
            i++;
        }
    }
}
