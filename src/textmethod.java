import java.util.Scanner;

public class textmethod {
    public static void main(String[] args) {
        System.out.println("请输入你的迟到时间和月薪");
        Scanner s=new Scanner(System.in);
        double a=s.nextDouble();
        double b=s.nextDouble();
        chidao(a,b);
    }
    public static double chidao(double a,double b) {
        System.out.println("迟到分钟数"+a);
        System.out.println("月薪"+b);
        double c=b/22.5;
        System.out.println("日薪"+c);
        if (a <= 10) {
            System.out.println("警告");
        } else if (a>=11&&a<=20) {
            System.out.println("罚款100元");
            b=b-100;
        } else if (a>=21&&a<=30) {
            System.out.println("罚款200元");
            b=b-200;
        } else if (a>=31&&a<=60) {
            System.out.println("扣除半日工资");
            b-=0.5*c;
        } else if (a>=61) {
            System.out.println("扣除3日工资");
            b-=3*c;
        }
        System.out.println("目前月薪为:"+b);
        return b;
    }
}
