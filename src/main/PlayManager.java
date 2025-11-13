package main;

//Draw the play area
//Manages tetrominoes
//Handles gameplay actions(deleting lines,adding scores etc.)

import mino.*;

import java.awt.*;
import java.util.ArrayList;
import mino.MinoFactory;

public class PlayManager{
    //Main play area
    private final int WIDTH = 360;
    private final int HEIGHT=600;
    private static int left_x;
    private static int right_x;
    private static int top_y;
    private static int bottom_y;

    //Mino
    private Mino currentMino;
    private final int MINO_START_X;
    private final int MINO_START_Y;
    private Mino nextMino;
    private final int NEXTMINO_X;
    private final int NEXTMINO_Y;
    private static final ArrayList<Block> staticBlocks = new ArrayList<>();
    private final MinoFactory minoFactory = new MinoFactory();

    //Others
    private static int dropInterval=60; //mino drops in every 60 frames
    private boolean GameOver;

    //Effect
    private boolean effectCounterOn;
    private int effectCounter;
    ArrayList<Integer> effectY = new ArrayList<>(); ;

    //Score
    private int level = 1;
    private int lines;
    private int score;

    // PlayManager.java
    public PlayManager() {
        left_x = (Game.getGameWidth()/2-(WIDTH/2));
        right_x = left_x+WIDTH;
        top_y=50;
        bottom_y=top_y+HEIGHT;

        MINO_START_X=left_x+(WIDTH/2)- Block.getSize();
        MINO_START_Y=top_y+ Block.getSize();

        NEXTMINO_X=right_x+175;
        NEXTMINO_Y=top_y+500;

        //Set the starting mino
        currentMino = minoFactory.pickMino();
        currentMino.setXY(MINO_START_X, MINO_START_Y);

        nextMino = minoFactory.pickMino();
        nextMino.setXY(NEXTMINO_X, NEXTMINO_Y);
    }

    //Getters and setters
    public static int getLeftX() {
        return left_x;
    }

    public static int getRightX() {
        return right_x;
    }

    public static int getBottomY() {
        return bottom_y;
    }

    public static ArrayList<Block> getStaticBlocks() {
        return staticBlocks;
    }

    public static int getDropInterval() {
        return dropInterval;
    }

    public boolean getGameOver() {
        return GameOver;
    }


    public void update(){
        try {
            //Check if the currentMino is active
            if(!currentMino.isActive()){
                //if the Mino is not active, put it into the staticBlock
                staticBlocks.add(currentMino.getBlocks()[0]);
                staticBlocks.add(currentMino.getBlocks()[1]);
                staticBlocks.add(currentMino.getBlocks()[2]);
                staticBlocks.add(currentMino.getBlocks()[3]);

                //Check if the game is over
                if(currentMino.getBlocks()[0].getX() == MINO_START_X && currentMino.getBlocks()[0].getY() == MINO_START_Y){
                    //this means the currentMino immediately collided a block and couldn't move at all
                    //so it's xy are the same with the nextMino
                    GameOver=true;
                }
                currentMino.setDeactivating(false);

                //replace the currentMino with the nextMino
                currentMino=nextMino;
                currentMino.setXY(MINO_START_X,MINO_START_Y);
                nextMino=minoFactory.pickMino();
                nextMino.setXY(NEXTMINO_X,NEXTMINO_Y);

                //when a mino becomes inactive, check if lines can be deleted
                checkDelete();
            }
            else {
                currentMino.update();
            }
        } catch (NullPointerException e) {
            System.err.println("[ERROR] Null pointer during update: " + e.getMessage());
            e.printStackTrace();
        } catch (IndexOutOfBoundsException e) {
            System.err.println("[ERROR] Index out of bounds during update: " + e.getMessage());
            e.printStackTrace();
        } catch (RuntimeException e) {
            System.err.println("[ERROR] Runtime exception during update: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void checkDelete() {
        int x = left_x;
        int y = top_y;
        int blockCount = 0;
        int lineCount = 0;

        while (x < right_x && y < bottom_y) {

            // считаем, сколько блоков стоит в клетке (x, y)
            for (int i = 0; i < staticBlocks.size(); i++) {
                Block<?> sb = staticBlocks.get(i);
                if (sb.getX() == x && sb.getY() == y) {
                    blockCount++;
                }
            }

            x += Block.getSize();

            if (x == right_x) {

                // если в линии 12 блоков — удаляем её
                if (blockCount == 12) {

                    effectCounterOn = true;
                    effectY.add(y);

                    // удаляем все блоки на этой линии
                    for (int i = staticBlocks.size() - 1; i > -1; i--) {
                        Block<?> sb = staticBlocks.get(i);
                        if (sb.getY() == y) {
                            staticBlocks.remove(i);
                        }
                    }

                    lineCount++;
                    lines++;

                    // ускоряем падение по мере роста уровня
                    if (lines % 10 == 0 && dropInterval > 1) {
                        level++;
                        if (dropInterval > 10) dropInterval -= 10;
                        else dropInterval -= 1;
                    }

                    // опускаем все блоки, которые были выше удалённой линии
                    for (int i = 0; i < staticBlocks.size(); i++) {
                        Block<?> sb = staticBlocks.get(i);
                        if (sb.getY() < y) {
                            sb.setY(sb.getY() + Block.getSize());
                        }
                    }
                }

                blockCount = 0;
                x = left_x;
                y += Block.getSize();
            }
        }

        // начисляем очки за удалённые линии
        if (lineCount > 0) {
            int singleLineScore = 10 * level;
            score += singleLineScore * lineCount;
        }
    }
    public void draw(Graphics2D g2){
        //Draw play area frame
        g2.setColor(Color.WHITE);
        g2.setStroke(new BasicStroke(4f));
        g2.drawRect(left_x-4, top_y-4, WIDTH+8, HEIGHT+8);

        //Draw next mino frame
        int x=right_x+100;
        int y=bottom_y-200;
        g2.drawRect(x,y,200,200);
        g2.setFont(new Font("Arial", Font.PLAIN, 30));
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g2.drawString("NEXT",x+60,y+60);

        //Draw score frame
        g2.drawRect(x,top_y,250,300);
        x+=40;
        y=top_y+90;
        g2.drawString("LEVEL: "+level,x,y);y+=70;
        g2.drawString("LINES: "+lines,x,y);y+=70;
        g2.drawString("SCORE: "+score,x,y);

        //Draw the current mino
        if(currentMino!=null){ //check if to avoid exception error
            currentMino.draw(g2);
        }

        //Draw the next mino
        nextMino.draw(g2);

        //Draw Static Blocks
        for(int i=0;i<staticBlocks.size();i++){
            staticBlocks.get(i).draw(g2);
        }

        //Draw effect
        if(effectCounterOn){
            effectCounter++;

            g2.setColor(Color.RED);
            for(int i=0;i<effectY.size();i++){
                g2.fillRect(left_x,effectY.get(i),WIDTH,Block.getSize());
            }
            if(effectCounter==10){
                effectCounterOn=false;
                effectCounter=0;
                effectY.clear();
            }
        }

        //Draw pause or Game over
        g2.setColor(Color.WHITE);
        g2.setFont(g2.getFont().deriveFont(50f));


        if(GameOver){
            x=left_x+25;
            y=top_y+320;
            g2.drawString("GAME OVER",x,y);
        }
        else if(KeyHandler.pausePressed){
            x=left_x+70;
            y=top_y+320;
            g2.drawString("PAUSED",x,y);
        }

        //Draw the game title
        x=35;
        y=top_y+320;
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Times New Roman",Font.ITALIC,60));
        g2.drawString("TETRIS GAME",x,y);
    }
}
