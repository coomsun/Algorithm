package 实验四;

// RoundRectangleShape.java
import java.awt.*;

class RoundRectangleShape extends Shape {
    private int x, y, width, height;

    public RoundRectangleShape(int x, int y, int width, int height, Color color, boolean filled) {
        super(color, filled);
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    @Override
    public void draw(Graphics2D g2d) {
        g2d.setColor(color);
        g2d.setStroke(new BasicStroke(2));
        if (filled) {
            g2d.fillRoundRect(x, y, width, height, 20, 20);
        } else {
            g2d.drawRoundRect(x, y, width, height, 20, 20);
        }
    }
}

