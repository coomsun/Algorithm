package 实验;
import java.util.Scanner;
public class 实验1x2 {
    public static void main(String[] args) {
            Scanner input = new Scanner(System.in);

            System.out.print("请输入一个正整数: ");
            int number = input.nextInt();

            if (number <= 0) {
                System.out.println("请输入大于0的整数！");
                return;
            }

            System.out.print(number + " 的素数因子有: ");
            findPrimeFactors(number);
        }

        public static void findPrimeFactors(int n) {
            for (int i = 2; i <= n; i++) {
                while (n % i == 0) {
                    System.out.print(i + " ");
                    n = n / i;
                }
            }
            System.out.println();
        }

    }
