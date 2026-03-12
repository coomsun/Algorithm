package 蓝桥杯;

public class 归并算法 {
    public static void main(String[] args) {
        int[] arr={12,4,3,3,5,5,6,222,2,1,1};
        long start=System.nanoTime();
        long end=System.nanoTime();
        System.out.println(end-start);
        System.out.println(process1(arr,0,10));
    }
    public static int process1(int[] arr,int l,int r){
        if (l==r){
            return arr[l];
        }
        int mid=l+((r-l)>>1);
        int left=process1(arr,l,mid);
        int right=process1(arr,mid+1,r);
        return Math.max(left,right);
    }
}


