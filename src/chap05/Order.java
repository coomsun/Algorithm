package chap05;
import chap03.Product;

public class Order {
    private Product product;
    private int amount;
    private Coupon coupon;

    public Order(Product product, int amount,int threshold,int discount) {
        this.product = product;
        this.amount = amount;
        this.coupon = new Coupon(threshold,discount);
    }
    public void showOrderInfo() {
        double totalprice =product.getPrice()*amount;
        int discount = coupon.calculateDiscount(totalprice);
        System.out.println("商品名称："+product.getName());
        System.out.println("商品价格："+product.getPrice());
        System.out.println("商品数量："+amount);
        System.out.println("优惠金额："+discount);
        System.out.println("实付金额："+(totalprice-discount));

    }
}
