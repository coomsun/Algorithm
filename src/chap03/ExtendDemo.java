package chap03;

public class ExtendDemo {
    public static void main(String[] args) {
        PhysicalProduct pp = new PhysicalProduct("华为mate70",7299.00,203.00);
        pp.show();
        System.out.println(pp.displayInfo());
        DigitalProduct dp = new DigitalProduct("百度地图",0.01,"123456");
        System.out.print(dp.displayInfo());
    }
}
