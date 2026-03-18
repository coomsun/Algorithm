package chap05;
import chap03.Product;

public class InterfaceDemo {
    public static void main(String[] args) {
        Product product = Product.createPhysicalProduct("华为手机", 7299, 672.08);
        Order order = new Order(product, 2, 9000, 1000);
        order.showOrderInfo();
    }
}
