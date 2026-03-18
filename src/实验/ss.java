package 实验;

import java.util.Scanner;

public class ss {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str1 = sc.nextLine();
        String str2= sc.nextLine();
        str1 = str1.toLowerCase();
        str2 = str2.toLowerCase();
        if (is_unique(str1, str2)){
            System.out.println("YES");
        }
        else{
            System.out.println("NO");
        }
    }
    public static boolean is_unique(String str1, String str2){
        int j=0;
        for(int i = 0; i < str1.length(); i++){
            for(int k = 0; k < str2.length(); k++){
                if(str1.charAt(i) == str2.charAt(k)){
                    j++;
                }
            }
        }
        if (j == str1.length()){
            return true;
        }else {
            return false;
        }
    }
}
