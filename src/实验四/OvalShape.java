package 实验四;

// OvalShape.java
import java.awt.*;

class OvalShape extends Shape {
    private int x, y, width, height;

    public OvalShape(int x, int y, int width, int height, Color color, boolean filled) {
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
            g2d.fillOval(x, y, width, height);
        } else {
            g2d.drawOval(x, y, width, height);
        }
    }
}

