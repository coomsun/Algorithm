package 实验;

import java.util.Scanner;

public class ss1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int s=0;
        int num=0;
        int n = sc.nextInt();
        int m = sc.nextInt();
        int[]  a = new int[n];
        int[]  b = new int[m];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        for (int i = 0; i < m; i++) {
            b[i] = sc.nextInt();
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                s=a[i]+b[j];
                if(s<=n+m&&isOk(s)){
                    num++;
                }
            }
        }
        System.out.println(num);
    }
    public static boolean isOk(int s){
        if(s==1){
            return false;
        }
        if(s==2){
            return true;
        }
        for (int i = 2; i < s/2; i++) {
            if(s%i==0){
                return false;
            }
        }
        return true;
    }
}