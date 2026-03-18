package 实验;

public class 实验2Demo {
    public static void main(String[] args) {
                实验2 myCard = new 实验2("13800138000", 100.0, "123456");
                System.out.println("卡号: " + myCard.getCardNumber());
                myCard.checkBalance();
                myCard.dial("10086");
                myCard.deduct(10.5);
                myCard.checkBalance();
                myCard.recharge(50.0);
                myCard.checkBalance();

                myCard.deduct(200.0);
            }
        }
