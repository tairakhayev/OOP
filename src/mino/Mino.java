package mino;

import main.KeyHandler;
import main.PlayManager;

import java.awt.*;

public abstract class Mino implements Rotatable {

    // 🔒 Инкапсуляция: массивы блоков теперь private
    private final Block<?>[] b = new Block[4];
    private final Block<?>[] tempB = new Block[4];

    // внутреннее состояние — тоже private
    private int autoDropCounter = 0;
    private int direction = 1; // 1..4
    private boolean leftCollision, rightCollision, bottomCollision;
    private boolean active = true;
    private boolean deactivating;
    private int deactivateCounter = 0;

    // ====== GETTERS (чтение извне) ======
    public Block<?>[] getBlocks() {
        return b;
    }
    public Block<?>[] getTempBlocks() {
        return tempB;
    }
    public boolean isActive() {
        return active;
    }


    // ====== SETTERS  ======
    public void setDeactivating(boolean value) {
        this.deactivating = value;
    }

    // ====== ЛОГИКА ======

    public void create(Color c) {
        for (int i = 0; i < 4; i++) {
            b[i] = new Block<>(c);
            tempB[i] = new Block<>(c);
        }
    }

    public abstract void setXY(int x, int y);

    public void updateXY(int direction) {
        checkRotationCollision();

        if (!leftCollision && !rightCollision && !bottomCollision) {
            this.direction = direction;
            for (int i = 0; i < 4; i++) {
                b[i].setX(tempB[i].getX());
                b[i].setY(tempB[i].getY());
            }
        }
    }

    public abstract void getDirection1();
    public abstract void getDirection2();
    public abstract void getDirection3();
    public abstract void getDirection4();

    // ====== Коллизии ======
    public void checkMovementCollision() {
        leftCollision = false;
        rightCollision = false;
        bottomCollision = false;

        checkStaticBlockCollision();

        for (Block<?> block : b) {
            if (block.getX() == PlayManager.getLeftX()) leftCollision = true;
            if (block.getX() + Block.getSize() == PlayManager.getRightX()) rightCollision = true;
            if (block.getY() + Block.getSize() == PlayManager.getBottomY()) bottomCollision = true;
        }
    }

    public void checkRotationCollision() {
        leftCollision = false;
        rightCollision = false;
        bottomCollision = false;

        checkStaticBlockCollision();

        for (Block<?> block : tempB) {
            if (block.getX() < PlayManager.getLeftX()) leftCollision = true;
            if (block.getX() + Block.getSize() > PlayManager.getRightX()) rightCollision = true;
            if (block.getY() + Block.getSize() > PlayManager.getBottomY()) bottomCollision = true;
        }
    }

    private void checkStaticBlockCollision() {
        for (Block<?> target : PlayManager.getStaticBlocks()) {
            int targetX = target.getX();
            int targetY = target.getY();

            for (Block<?> block : b) {
                if (block.getY() + Block.getSize() == targetY && block.getX() == targetX) bottomCollision = true;
                if (block.getX() - Block.getSize() == targetX && block.getY() == targetY) leftCollision = true;
                if (block.getX() + Block.getSize() == targetX && block.getY() == targetY) rightCollision = true;
            }
        }
    }

    // ====== Update ======
    public void update() {
        if (deactivating) deactivating();

        if (KeyHandler.upPressed) {
            switch (direction) {
                case 1 -> getDirection2();
                case 2 -> getDirection3();
                case 3 -> getDirection4();
                case 4 -> getDirection1();
            }
            KeyHandler.upPressed = false;
        }

        checkMovementCollision();

        if (KeyHandler.downPressed) {
            if (!bottomCollision) {
                for (Block<?> block : b) {
                    block.setY(block.getY() + Block.getSize());   // ↓
                }
                autoDropCounter = 0;
            }
            KeyHandler.downPressed = false;
        }

        if (KeyHandler.leftPressed) {
            if (!leftCollision) {
                for (Block<?> block : b) {
                    block.setX(block.getX() - Block.getSize());   // ←
                }
            }
            KeyHandler.leftPressed = false;
        }

        if (KeyHandler.rightPressed) {
            if (!rightCollision) {
                for (Block<?> block : b) {
                    block.setX(block.getX() + Block.getSize());   // →
                }
            }
            KeyHandler.rightPressed = false;
        }

        if (bottomCollision) {
            deactivating = true;
        } else {
            autoDropCounter++;
            if (autoDropCounter == PlayManager.getDropInterval()) {
                for (Block<?> block : b) {
                    block.setY(block.getY() + Block.getSize());   // авто-падение ↓
                }
                autoDropCounter = 0;
            }
        }
    }


    private void deactivating() {
        deactivateCounter++;
        if (deactivateCounter == 45) {
            deactivateCounter = 0;
            checkMovementCollision();
            if (bottomCollision) active = false;
        }
    }

    public void draw(Graphics2D g2) {
        for (Block<?> block : b) {
            block.draw(g2);
        }
    }
}
