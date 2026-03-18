package 实验四;

// Shape.java
import java.awt.*;

abstract class Shape {
    protected Color color;
    protected boolean filled;

    public Shape(Color color, boolean filled) {
        this.color = color;
        this.filled = filled;
    }

    public abstract void draw(Graphics2D g2d);
}

