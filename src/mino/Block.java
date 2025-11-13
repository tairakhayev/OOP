package mino;

import java.awt.*;

public class Block<T> {
    private int x, y;
    private static final int SIZE = 30;//30x30 size
    private Color color;
    private T data;

    public int getX() { return x; }
    public void setX(int x) { this.x = x; }

    public int getY() { return y; }
    public void setY(int y) { this.y = y; }

    public static int getSize() { return SIZE; }

    public Block(Color color) {
        this.color = color;
    }

    public Block(Color color, int x, int y) {
        this.color = color;
        this.x = x;
        this.y = y;
    }

    public void setData(T data) {
        this.data = data;
    }


    public void draw(Graphics2D g2) {
        g2.setColor(color);
        g2.fillRect(x, y, SIZE, SIZE);
    }

    //overloading
    public void draw(Graphics2D g2, boolean withBorder) {
        g2.setColor(color);
        g2.fillRect(x, y, SIZE, SIZE);

        if (withBorder) {
            g2.setColor(Color.BLACK);
            g2.drawRect(x, y, SIZE, SIZE);
        }
    }
}