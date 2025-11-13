package mino;

import java.awt.*;

public class Mino_Bar extends Mino {

    public Mino_Bar() {
        create(Color.CYAN);

        Block<String> demoBlock = new Block<>(Color.CYAN, 0, 0);
        demoBlock.setData("BarBlock");
    }

    @Override
    public void draw(Graphics2D g2) {
        for (Block<?> block : getBlocks()) {
            block.draw(g2, true);
        }
    }

    @Override
    public void setXY(int x, int y) {
        Block<?>[] b = getBlocks();

        b[0].setX(x);
        b[0].setY(y);
        b[1].setX(b[0].getX() - Block.getSize());
        b[1].setY(b[0].getY());
        b[2].setX(b[0].getX() + Block.getSize());
        b[2].setY(b[0].getY());
        b[3].setX(b[0].getX() + Block.getSize() * 2);
        b[3].setY(b[0].getY());
    }

    @Override
    public void getDirection1() {
        Block<?>[] b = getBlocks();
        Block<?>[] t = getTempBlocks();

        t[0].setX(b[0].getX());
        t[0].setY(b[0].getY());
        t[1].setX(b[0].getX() - Block.getSize());
        t[1].setY(b[0].getY());
        t[2].setX(b[0].getX() + Block.getSize());
        t[2].setY(b[0].getY());
        t[3].setX(b[0].getX() + Block.getSize() * 2);
        t[3].setY(b[0].getY());

        updateXY(1);
    }

    @Override
    public void getDirection2() {
        Block<?>[] b = getBlocks();
        Block<?>[] t = getTempBlocks();

        t[0].setX(b[0].getX());
        t[0].setY(b[0].getY());
        t[1].setX(b[0].getX());
        t[1].setY(b[0].getY() - Block.getSize());
        t[2].setX(b[0].getX());
        t[2].setY(b[0].getY() + Block.getSize());
        t[3].setX(b[0].getX());
        t[3].setY(b[0].getY() + Block.getSize() * 2);

        updateXY(2);
    }

    @Override
    public void getDirection3() {
        getDirection1();
    }

    @Override
    public void getDirection4() {
        getDirection2();
    }
}
