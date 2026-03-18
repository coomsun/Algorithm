package 实验;

public class 实验2 {
        private String cardNumber;
        private double balance;
        private String password;
        public 实验2(String cardNumber, double balance, String password) {
            this.cardNumber = cardNumber;
            this.balance = balance;
            this.password = password;
        }
        public void dial(String phoneNumber) {
            System.out.println("正在拨打号码: " + phoneNumber);
        }

        public boolean deduct(double amount) {
            if (balance >= amount) {
                balance -= amount;
                System.out.println("扣款成功，扣除金额: " + amount + "元");
                return true;
            } else {
                System.out.println("余额不足，扣款失败");
                return false;
            }
        }
        public double checkBalance() {
            System.out.println("当前余额: " + balance + "元");
            return balance;

        }

        public boolean verifyPassword(String inputPassword) {
            if (inputPassword==password) {
                return true;
            }
            return false;
        }

        public String getCardNumber() {
            return cardNumber;
        }
        public void recharge(double amount) {
            if (amount > 0) {
                balance += amount;
                System.out.println("充值成功，充值金额: " + amount + "元");
            }
        }
    }
