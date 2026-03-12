package 蓝桥杯;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;
public class 排序快速算法 {
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        int []arr=new int[10];
        for (int i=0;i<10;i++){
            System.out.println("请输入第"+i+"数");
            arr[i]=sc.nextInt();
        }
        Arrays.sort(arr);
        System.out.println("排序完后的数组为"+Arrays.toString(arr)+"。");
    }
}
