package 实验五;

import javax.swing.*;
import java.awt.*;

public class BallAnimation extends JPanel implements Runnable {
    private int x = 0;
    private int ballSize = 10;
    private boolean running = true;

    public BallAnimation() {
        setPreferredSize(new Dimension(800, 200));
        setBackground(Color.WHITE);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // 绘制球体
        g2d.setColor(Color.RED);
        g2d.fillOval(x, getHeight()/2 - ballSize/2, ballSize, ballSize);
    }

    @Override
    public void run() {
        while(running && x < getWidth()) {
            x += 2;
            ballSize = 10 + (x * 20 / getWidth()); // 球逐渐变大

            repaint();

            try {
                Thread.sleep(50);
            } catch(InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public void stopAnimation() {
        running = false;
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ball Animation");
        BallAnimation animation = new BallAnimation();

        frame.add(animation);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        // 启动动画线程
        Thread animationThread = new Thread(animation);
        animationThread.start();
    }
}
