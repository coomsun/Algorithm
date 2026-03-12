package 蓝桥杯;

public class 匿名函数测试 {
    public static void main(String[] args) {
        int a = 10;
        int b = 10;
        a=a^b;
        b=a^b;
        a=a^b;
        System.out.println(a+" "+b);
        System.out.println(a^b);
        int[] arr1 =new int[3];
        arr1[0]=a;
        arr1[1]=b;
        arr1[0]=arr1[0]^arr1[0];
        arr1[0]=arr1[0]^arr1[0];
        arr1[0]=arr1[0]^arr1[0];
        System.out.println(arr1[0]+" "+arr1[0]);
    }
}
