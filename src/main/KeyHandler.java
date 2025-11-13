package main;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyHandler implements KeyListener {

    public static boolean upPressed,downPressed,leftPressed,rightPressed,pausePressed;

    public void keyTyped(KeyEvent e) {

    }

    public void keyPressed(KeyEvent e) {

        int code=e.getKeyCode();

        if(code==KeyEvent.VK_UP){
            upPressed=true;
        }
        if(code==KeyEvent.VK_DOWN){
            downPressed=true;
        }
        if(code==KeyEvent.VK_LEFT){
            leftPressed=true;
        }
        if(code==KeyEvent.VK_RIGHT){
            rightPressed=true;
        }
        if(code==KeyEvent.VK_SPACE){
            if(pausePressed){
                pausePressed=false;
            }
            else{
                pausePressed=true;
            }
        }

    }

    public void keyReleased(KeyEvent e) {

    }
}
