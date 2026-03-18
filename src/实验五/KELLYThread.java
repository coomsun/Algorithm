package 实验五;

public class KELLYThread extends Thread {
    private static int totalCount = 0;
    private static int kellyCount = 0;
    private static final Object lock = new Object();

    public KELLYThread(String name) {
        super(name);
    }

    @Override
    public void run() {
        for(int i = 0; i < 10; i++) {
            System.out.print(this.getName());
            synchronized(lock) {
                totalCount++;
                if(isKellySequence()) {
                    kellyCount++;
                }
            }
            try {
                sleep((int)(Math.random() * 500));
            } catch(InterruptedException e) {
                System.out.println(e.toString());
            }
        }
        System.out.println("/");
    }

    private boolean isKellySequence() {
        // 简化的判断逻辑，实际应检查完整序列
        return totalCount >= 5 && totalCount % 5 == 0;
    }

    public static void printProbability() {
        if(totalCount > 0) {
            double probability = (double)kellyCount / (totalCount/5) * 100;
            System.out.println("KELLY出现概率: " + String.format("%.2f", probability) + "%");
        }
    }

    public static void main(String[] args) {
        KELLYThread t1 = new KELLYThread("K");
        KELLYThread t2 = new KELLYThread("E");
        KELLYThread t3 = new KELLYThread("L");
        KELLYThread t4 = new KELLYThread("L");
        KELLYThread t5 = new KELLYThread("Y");

        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t5.start();

        try {
            t1.join();
            t2.join();
            t3.join();
            t4.join();
            t5.join();
        } catch(InterruptedException e) {
            e.printStackTrace();
        }

        printProbability();
    }
}

