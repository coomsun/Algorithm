package 实验四;

// DrawingPanel.java
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class DrawingPanel extends JPanel implements MouseListener, MouseMotionListener {
    private ArrayList<Shape> shapes = new ArrayList<>();
    private Point startPoint, endPoint;
    private Color currentColor = Color.BLACK;
    private String currentTool = "line";
    private boolean filled = false;

    public DrawingPanel() {
        setBackground(Color.WHITE);
        addMouseListener(this);
        addMouseMotionListener(this);
    }

    public void setCurrentColor(Color color) {
        this.currentColor = color;
    }

    public void setCurrentTool(String tool) {
        this.currentTool = tool;
    }

    public void setFilled(boolean filled) {
        this.filled = filled;
    }

    public void clear() {
        shapes.clear();
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        // 绘制已保存的形状
        for (Shape shape : shapes) {
            shape.draw(g2d);
        }

        // 绘制当前正在绘制的形状
        if (startPoint != null && endPoint != null) {
            drawTemporaryShape(g2d);
        }
    }

    private void drawTemporaryShape(Graphics2D g2d) {
        g2d.setColor(currentColor);
        g2d.setStroke(new BasicStroke(2));

        int x = Math.min(startPoint.x, endPoint.x);
        int y = Math.min(startPoint.y, endPoint.y);
        int width = Math.abs(endPoint.x - startPoint.x);
        int height = Math.abs(endPoint.y - startPoint.y);

        switch (currentTool) {
            case "line":
                g2d.drawLine(startPoint.x, startPoint.y, endPoint.x, endPoint.y);
                break;
            case "rectangle":
                if (filled) {
                    g2d.fillRect(x, y, width, height);
                } else {
                    g2d.drawRect(x, y, width, height);
                }
                break;
            case "oval":
                if (filled) {
                    g2d.fillOval(x, y, width, height);
                } else {
                    g2d.drawOval(x, y, width, height);
                }
                break;
            case "roundRect":
                if (filled) {
                    g2d.fillRoundRect(x, y, width, height, 20, 20);
                } else {
                    g2d.drawRoundRect(x, y, width, height, 20, 20);
                }
                break;
        }
    }

    @Override
    public void mousePressed(MouseEvent e) {
        startPoint = e.getPoint();
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        endPoint = e.getPoint();
        repaint();
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        if (startPoint != null && e.getPoint() != null) {
            endPoint = e.getPoint();
            Shape shape = createShape();
            if (shape != null) {
                shapes.add(shape);
            }
        }
        startPoint = null;
        endPoint = null;
        repaint();
    }

    private Shape createShape() {
        int x = Math.min(startPoint.x, endPoint.x);
        int y = Math.min(startPoint.y, endPoint.y);
        int width = Math.abs(endPoint.x - startPoint.x);
        int height = Math.abs(endPoint.y - startPoint.y);

        switch (currentTool) {
            case "line":
                return new LineShape(startPoint.x, startPoint.y, endPoint.x, endPoint.y, currentColor);
            case "rectangle":
                return new RectangleShape(x, y, width, height, currentColor, filled);
            case "oval":
                return new OvalShape(x, y, width, height, currentColor, filled);
            case "roundRect":
                return new RoundRectangleShape(x, y, width, height, currentColor, filled);
        }
        return null;
    }

    // 鼠标事件空实现
    @Override
    public void mouseClicked(MouseEvent e) {}

    @Override
    public void mouseEntered(MouseEvent e) {}

    @Override
    public void mouseExited(MouseEvent e) {}

    @Override
    public void mouseMoved(MouseEvent e) {}
}

