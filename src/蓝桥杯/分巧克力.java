package 蓝桥杯;

import java.util.Scanner;

public class 分巧克力 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();
        long k = sc.nextLong();
        long [] a = new long[(int) n];
        long [] b = new long[(int) n];
        for(int i=0;i<n;i++){
            a[i]=sc.nextLong();
            b[i]=sc.nextLong();
        }
    }
}
