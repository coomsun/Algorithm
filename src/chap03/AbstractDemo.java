package chap03;

public class AbstractDemo {
    public static void main(String[] args) {
        PhysicalProduct p1 = new PhysicalProduct("P1", 10, 10);
        DigitalProduct p2 = new DigitalProduct("P2", 20, "1234");
        sendProducts(p1, p2);
    }
    public static void sendProducts(Product... products){
        for (int i = 0; i < products.length; i++) {
            Product product = products[i];
            product.sendProduct();
        }
    }
}
