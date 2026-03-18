package 实验四;

// RectangleShape.java
import java.awt.*;

class RectangleShape extends Shape {
    private int x, y, width, height;

    public RectangleShape(int x, int y, int width, int height, Color color, boolean filled) {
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
            g2d.fillRect(x, y, width, height);
        } else {
            g2d.drawRect(x, y, width, height);
        }
    }
}

