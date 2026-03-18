package chap03;

public abstract class Product extends Grandpa{
    private String name;
    private double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String displayInfo() {
        return "商品名称: " + name + "\n商品价格: " + price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
    public abstract void sendProduct();
    public static PhysicalProduct createPhysicalProduct(String name, double price, double weight) {
        return new PhysicalProduct(name, price, weight);
    }
}