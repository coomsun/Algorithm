package 蓝桥杯;

import java.util.Scanner;

public class 异或操作 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int a=0,b,c=0;
        for(int i=0;i<arr.length;i++){
            c^=arr[i];
        }
        int right;
        right=c&(-c);
        for(int i=0;i<arr.length;i++){
            if((arr[i]&right)==0){
                a^=arr[i];
            }
        }
        System.out.println(a+" "+(c^a));
    }

}
