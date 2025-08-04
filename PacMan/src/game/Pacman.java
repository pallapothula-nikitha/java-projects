package game;

import java.awt.*;
import java.awt.event.KeyEvent;

public class Pacman {
    private int x, y;
    private int dx, dy;
    private final int SIZE = 35;
    private int angle = 45; // Default facing right
    private GamePanel gamePanel;

    public Pacman(int x, int y,GamePanel g) {
        this.x = x;
        this.y = y;
        gamePanel = g;
    }

    public void draw(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillArc(x, y, SIZE, SIZE, angle, 270);
    }

    public void move() {
        int newX = x + dx;
        int newY = y + dy;

        if (!gamePanel.isWall(newX, newY)) {
            x = newX;
            y = newY;
            gamePanel.checkDotCollision(x, y);
        }
    }


    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        if (key == KeyEvent.VK_LEFT) {
            dx = -2; dy = 0;
            angle = 225; // Facing left
        } else if (key == KeyEvent.VK_RIGHT) {
            dx = 2; dy = 0;
            angle = 45; // Facing right
        } else if (key == KeyEvent.VK_UP) {
            dy = -2; dx = 0;
            angle = 135; // Facing up
        } else if (key == KeyEvent.VK_DOWN) {
            dy = 2; dx = 0;
            angle = 315; // Facing down
        }
    }

    public void keyReleased(KeyEvent e) {
        dx = 0;
        dy = 0;
    }
}
