package mino;

import java.awt.*;

public class Mino_Z1 extends Mino {

    public Mino_Z1() {
        create(Color.RED);

        Block<String> demoBlock = new Block<>(Color.RED, 0, 0);
        demoBlock.setData("Z1Block");
    }

    @Override
    public void setXY(int x, int y) {
        //   o
        // o o
        // o
        Block<?>[] b = getBlocks();

        b[0].setX(x);
        b[0].setY(y);

        b[1].setX(b[0].getX());
        b[1].setY(b[0].getY() - Block.getSize());

        b[2].setX(b[0].getX() - Block.getSize());
        b[2].setY(b[0].getY());

        b[3].setX(b[0].getX() - Block.getSize());
        b[3].setY(b[0].getY() + Block.getSize());
    }

    @Override
    public void getDirection1() {
        //   o
        // o o
        // o
        Block<?>[] b = getBlocks();
        Block<?>[] t = getTempBlocks();

        t[0].setX(b[0].getX());
        t[0].setY(b[0].getY());

        t[1].setX(b[0].getX());
        t[1].setY(b[0].getY() - Block.getSize());

        t[2].setX(b[0].getX() - Block.getSize());
        t[2].setY(b[0].getY());

        t[3].setX(b[0].getX() - Block.getSize());
        t[3].setY(b[0].getY() + Block.getSize());

        updateXY(1);
    }

    @Override
    public void getDirection2() {
        // o
        // o o
        //   o
        Block<?>[] b = getBlocks();
        Block<?>[] t = getTempBlocks();

        t[0].setX(b[0].getX());
        t[0].setY(b[0].getY());

        t[1].setX(b[0].getX() + Block.getSize());
        t[1].setY(b[0].getY());

        t[2].setX(b[0].getX());
        t[2].setY(b[0].getY() - Block.getSize());

        t[3].setX(b[0].getX() - Block.getSize());
        t[3].setY(b[0].getY() - Block.getSize());

        updateXY(2);
    }

    @Override public void getDirection3() { getDirection1(); }
    @Override public void getDirection4() { getDirection2(); }
}
