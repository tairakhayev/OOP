package main;

import javax.swing.*;
import java.awt.*;

public abstract class Game extends JPanel implements Runnable, Launch {
    private static final int WIDTH = 1280;
    private static final int HEIGHT = 720;
    private static final int FPS = 60;
    private final long speedNanos;// <-- скорость режима (нс)
    private Thread gameThread;
    private PlayManager pm;

    //Setters getters
    public static int getGameWidth(){ return WIDTH; }
    public Thread getGameThread(){ return gameThread; }
    public void setGameThread(Thread t){ this.gameThread = t; }

    // ⚙️ режим передаёт скорость сюда
    public Game(long speedNanos){
        this.speedNanos = speedNanos;

        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setLayout(null);

        addKeyListener(new KeyHandler());
        setFocusable(true);

        pm = new PlayManager();
    }

    // ✅ единый игровой цикл для всех режимов
    @Override
    public final void run() {
        System.out.println("Game Started");
        double drawInterval = speedNanos / (double) FPS;
        double delta = 0;
        long lastTime = System.nanoTime();

        while (getGameThread() != null) {
            long currentTime = System.nanoTime();
            delta += (currentTime - lastTime) / drawInterval;
            lastTime = currentTime;

            if (delta >= 1) {
                update();
                repaint();
                delta--;
            }
        }
    }

    @Override
    // ✅ общий запуск потока
    public void launchGame(){
        setGameThread(new Thread(this));
        getGameThread().start();
    }

    public void update(){
        if(!KeyHandler.pausePressed && !pm.getGameOver()) pm.update();
    }

    @Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        pm.draw(g2);
    }
}
