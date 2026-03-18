/**
 * 骰子游戏
 */
public class test2 {
    public static void main(String[] args) {
        int age=(int)(120*Math.random());
        System.out.println("年龄为"+age);
        if(age<15){
            System.out.println("儿童");
        } else if (age>=15&&age<=24) {
            System.out.println("青年");
        } else if (age<45) {
            System.out.println("中年");
        }
        /*int i=(int)(6*Math.random())+1;
        int j=(int)(6*Math.random())+1;
        int k=(int)(6*Math.random())+1;
        int s=i+j+k;
        if(s>15){
            System.out.println("手气不错");
            System.out.println(s);
        } else if (s>=10&&s<=15) {
            System.out.println(s);
            System.out.println("一般");
        } else if (s<10) {
            System.out.println(s);
            System.out.println("不怎么样");
        }
        int a=3,b=4;
        boolean c=a<b?true:false;
        System.out.println(c);*/
    }
}
