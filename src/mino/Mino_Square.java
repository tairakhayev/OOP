package mino;

import java.awt.*;

public class Mino_Square extends Mino {

    public Mino_Square() {
        create(Color.YELLOW);

        Block<String> demoBlock = new Block<>(Color.YELLOW, 0, 0);
        demoBlock.setData("SquareBlock");
    }

    @Override
    public void setXY(int x, int y) {
        // o o
        // o o
        Block<?>[] b = getBlocks();

        b[0].setX(x);
        b[0].setY(y);

        b[1].setX(b[0].getX());
        b[1].setY(b[0].getY() + Block.getSize());

        b[2].setX(b[0].getX() + Block.getSize());
        b[2].setY(b[0].getY());

        b[3].setX(b[2].getX());
        b[3].setY(b[1].getY());
    }

    private void applyNoRotation(int dir) {
        // Копируем текущие координаты в tempB (геометрия не меняется)
        Block<?>[] b = getBlocks();
        Block<?>[] t = getTempBlocks();

        for (int i = 0; i < 4; i++) {
            t[i].setX(b[i].getX());
            t[i].setY(b[i].getY());
        }
        updateXY(dir);  // фиксируем ту же ориентацию
    }

    @Override public void getDirection1() { applyNoRotation(1); }
    @Override public void getDirection2() { applyNoRotation(2); }
    @Override public void getDirection3() { applyNoRotation(3); }
    @Override public void getDirection4() { applyNoRotation(4); }
}
