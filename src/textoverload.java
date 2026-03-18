import java.util.Scanner;

public class textoverload {
    public static void main(String[] args) {
        long starttime=System.currentTimeMillis();
        System.out.println("请输入fibonacci数列的项数");
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int m=fib(n);
        long endtime=System.currentTimeMillis();
        System.out.println(endtime-starttime);
        System.out.println(m);
        System.out.println("请输入阶乘的数字");
        int c=s.nextInt();
        System.out.println(zz(c));


    }
    public static int fib(int a){
        if(a<=1){
            return a;
        }
        return fib(a-1)+fib(a-2);
    }
    public static int zz(int b){
        if (b<=1){
            return 1;
        }
        return b*zz(b-1);
    }
}
