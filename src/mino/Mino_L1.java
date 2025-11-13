package mino;

import java.awt.*;

public class Mino_L1 extends Mino {

    public Mino_L1() {
        create(Color.ORANGE);

        Block<String> demoBlock = new Block<>(Color.ORANGE, 0, 0);
        demoBlock.setData("L1Block");
    }

    @Override
    public void setXY(int x, int y) {
        // o
        // o
        // o o
        // b[0] – середина; b[1] – верх; b[2] – низ; b[3] – низ справа
        Block<?>[] b = getBlocks();

        b[0].setX(x);
        b[0].setY(y);
        b[1].setX(b[0].getX());
        b[1].setY(b[0].getY() - Block.getSize());
        b[2].setX(b[0].getX());
        b[2].setY(b[0].getY() + Block.getSize());
        b[3].setX(b[0].getX() + Block.getSize());
        b[3].setY(b[0].getY() + Block.getSize());
    }

    @Override
    public void getDirection1() {
        // o
        // o
        // o o
        Block<?>[] b = getBlocks();
        Block<?>[] t = getTempBlocks();

        t[0].setX(b[0].getX());
        t[0].setY(b[0].getY());
        t[1].setX(b[0].getX());
        t[1].setY(b[0].getY() - Block.getSize());
        t[2].setX(b[0].getX());
        t[2].setY(b[0].getY() + Block.getSize());
        t[3].setX(b[0].getX() + Block.getSize());
        t[3].setY(b[0].getY() + Block.getSize());

        updateXY(1);
    }

    @Override
    public void getDirection2() {
        // o o o
        // o
        Block<?>[] b = getBlocks();
        Block<?>[] t = getTempBlocks();

        t[0].setX(b[0].getX());
        t[0].setY(b[0].getY());
        t[1].setX(b[0].getX() + Block.getSize());
        t[1].setY(b[0].getY());
        t[2].setX(b[0].getX() - Block.getSize());
        t[2].setY(b[0].getY());
        t[3].setX(b[0].getX() - Block.getSize());
        t[3].setY(b[0].getY() + Block.getSize());

        updateXY(2);
    }

    @Override
    public void getDirection3() {
        // o o
        //   o
        //   o
        Block<?>[] b = getBlocks();
        Block<?>[] t = getTempBlocks();

        t[0].setX(b[0].getX());
        t[0].setY(b[0].getY());
        t[1].setX(b[0].getX());
        t[1].setY(b[0].getY() + Block.getSize());
        t[2].setX(b[0].getX());
        t[2].setY(b[0].getY() - Block.getSize());
        t[3].setX(b[0].getX() - Block.getSize());
        t[3].setY(b[0].getY() - Block.getSize());

        updateXY(3);
    }

    @Override
    public void getDirection4() {
        //   o
        // o o o
        Block<?>[] b = getBlocks();
        Block<?>[] t = getTempBlocks();

        t[0].setX(b[0].getX());
        t[0].setY(b[0].getY());
        t[1].setX(b[0].getX() - Block.getSize());
        t[1].setY(b[0].getY());
        t[2].setX(b[0].getX() + Block.getSize());
        t[2].setY(b[0].getY());
        t[3].setX(b[0].getX() + Block.getSize());
        t[3].setY(b[0].getY() - Block.getSize());

        updateXY(4);
    }
}
