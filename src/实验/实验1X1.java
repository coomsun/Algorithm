package 实验;

public class 实验1X1 {
    public static void main(String args[])
    {
        int x,y,z;
        x=10;
        y=25;
        z=mod(x,y);
        System.out.println(x+"%"+y+"="+z);


        int m=mul(x,y,z);
        System.out.printf("%d、%d和%d相乘的值为：%d\n",x,y,z,m);

    }
    private static int mod(int a,int b)
    {
        int c=a%b;
        return c;
    }

    private static int mul(int a,int b,int c)
    {
        int m;
        m=a*b*c;
        return m;
    }

}
