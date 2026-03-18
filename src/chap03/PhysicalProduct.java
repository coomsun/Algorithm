package chap03;
public class PhysicalProduct  extends Product {
    private double weight;

    public PhysicalProduct(String name, double price, double weight) {
        super(name, price);
        this.weight = weight;
    }
    public void sendProduct() {
        System.out.println("正在快递发货");
    }

    public String displayInfo() {
        return super.displayInfo()+","+weight;
    }
    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

}
