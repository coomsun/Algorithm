public class swich {
    public static void main(String[] args) {
         int grade=(int)(4*Math.random()+1);
        System.out.println(grade);
         switch (grade){
             case 1:
                 System.out.println("大一");
                 break;
             case 2:
                 System.out.println("大二");
                 break;
             case 3:
                 System.out.println("大三");
                 break;
             case 4:
                 System.out.println("大四");
         }
        
    }
}
