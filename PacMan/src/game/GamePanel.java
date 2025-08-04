//package game;
//
//import javax.swing.*;
//import java.awt.*;
//import java.awt.event.*;
//
//public class GamePanel extends JPanel implements ActionListener, KeyListener {
//    private Timer timer;
//    private Pacman pacman;
//    
//
//    public GamePanel() {
//        this.setPreferredSize(new Dimension(750, 750));
//        this.setBackground(Color.BLACK);
//        this.setFocusable(true);
//        this.addKeyListener(this);
//
//        pacman = new Pacman(620, 630);
//        timer = new Timer(20, this);
//        timer.start();
//    }
//
//    @Override
//    public void paintComponent(Graphics g) {
//        super.paintComponent(g);
//        drawMaze(g);
//        pacman.draw(g);
//    }
//
//    private void drawMaze(Graphics g) {
//        g.setColor(Color.BLUE);
//        //Borders
//        g.fillRect(0, 0, 20, 750);
//        g.fillRect(0, 0, 750, 20);
//        g.fillRect(730, 0, 20, 750);  
//        g.fillRect(0, 670, 730, 20);
//        
//        //Villans Wall
//        g.fillRect(280, 280, 20, 80);
//        g.fillRect(280, 360, 120, 20);
//        g.fillRect(380, 280, 20, 80);
//        
//        
//        //First wall
//        g.fillRect(75, 65, 440, 20); // Example wall
//        g.fillRect(505, 20, 20, 65);
// 
//        //Second Wall
//        g.fillRect(85, 130, 200, 20);
//        g.fillRect(330, 130, 250, 20);
//        
//        //Third Wall
//        g.fillRect(150, 210, 370,20);
//        
//        //Fourth Wall
//        g.fillRect(400, 280, 120, 20);
//        g.fillRect(220, 280, 80, 20);
//        
//        //First left side wall
//        g.fillRect(75, 130, 20, 330); // Another wall
//        g.fillRect(20, 130, 65, 20);
//        g.fillRect(20, 460, 75, 20);
//        
//        //Second left Wall
//        g.fillRect(150, 130, 20, 350);
//        
//        // Third left Wall
//        g.fillRect(220, 300, 20, 180);
//    
//        
//        //Bottom wall
//        g.fillRect(20, 605, 300, 20);
//        g.fillRect(375, 605, 205, 20);
//        g.fillRect(375, 605, 20, 65);
//        g.fillRect(580, 605, 20, 65);
//        
//      //Second Bottom Wall
//        g.fillRect(80, 530, 520, 20);
//        
//        //Third Bottom Wall
//        g.fillRect(280, 460, 300, 20);
//        
//        //FOurth Bottom Wall
//        g.fillRect(440, 360, 80, 20);
//        
//        //First right wall
//        g.fillRect(660, 20, 20, 195);
//        g.fillRect(660, 270, 20, 170);
//        g.fillRect(660, 490, 20, 200);
//        
//        
//        //Second right Wall
//        g.fillRect(580, 70, 20, 410);
//        
//        //Third right Wall
//        g.fillRect(500, 380, 20, 80);
//    }
//
//    @Override
//    public void actionPerformed(ActionEvent e) {
//        pacman.move();
//        repaint();
//    }
//
//    @Override
//    public void keyPressed(KeyEvent e) {
//        pacman.keyPressed(e);
//    }
//
//    @Override
//    public void keyReleased(KeyEvent e) {
//        pacman.keyReleased(e);
//    }
//
//    @Override
//    public void keyTyped(KeyEvent e) {}
//}



package game;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

public class GamePanel extends JPanel implements ActionListener, KeyListener {
    private Timer timer;
    private Pacman pacman;
    private List<Rectangle> walls;
    private List<Point> dots;
    private int score = 0;
    private boolean gameWon = false;


    public GamePanel() {
        this.setPreferredSize(new Dimension(750, 750));
        this.setBackground(Color.BLACK);
        this.setFocusable(true);
        this.addKeyListener(this);

        initializeWalls();
        initializeDots();

        pacman = new Pacman(620, 630, this);
        timer = new Timer(20, this);
        timer.start();
    }

//    private void initializeWalls() {
//        walls = new ArrayList<>();
//        walls.add(new Rectangle(20, 605, 300, 20));
//        walls.add(new Rectangle(0, 0, 20, 750));
//        walls.add(new Rectangle(0, 0, 750, 20));
//        walls.add(new Rectangle(730, 0, 20, 750));
//        walls.add(new Rectangle(0, 670, 730, 20));
//        walls.add(new Rectangle(280, 280, 20, 80));
//        walls.add(new Rectangle(280, 360, 120, 20));
//        walls.add(new Rectangle(380, 280, 20, 80));
//        walls.add(new Rectangle(75, 65, 440, 20));
//        walls.add(new Rectangle(505, 20, 20, 65));
//        walls.add(new Rectangle(85, 130, 200, 20));
//        walls.add(new Rectangle(330, 130, 250, 20));
//        walls.add(new Rectangle(150, 210, 370, 20));
//        walls.add(new Rectangle(400, 280, 120, 20));
//        walls.add(new Rectangle(220, 280, 80, 20));
//        walls.add(new Rectangle(75, 130, 20, 330));
//        walls.add(new Rectangle(20, 130, 65, 20));
//        walls.add(new Rectangle(20, 460, 75, 20));
//        walls.add(new Rectangle(150, 130, 20, 350));
//        walls.add(new Rectangle(220, 300, 20, 180));
//        walls.add(new Rectangle(375, 605, 205, 20));
//        walls.add(new Rectangle(375, 605, 20, 65));
//        walls.add(new Rectangle(580, 605, 20, 65));
//        walls.add(new Rectangle(80, 530, 520, 20));
//        walls.add(new Rectangle(280, 460, 300, 20));
//        walls.add(new Rectangle(440, 360, 80, 20));
//        walls.add(new Rectangle(660, 20, 20, 195));
//        walls.add(new Rectangle(660, 270, 20, 170));
//        walls.add(new Rectangle(660, 490, 20, 200));
//        walls.add(new Rectangle(580, 70, 20, 410));
//        walls.add(new Rectangle(500, 380, 20, 80));
//    }
    
    private void initializeWalls() {
        walls = new ArrayList<>();

        // Borders (aligned to grid)
        walls.add(new Rectangle(0, 0, 20, 750));     // Left
        walls.add(new Rectangle(0, 0, 750, 20));     // Top
        walls.add(new Rectangle(730, 0, 20, 750));   // Right
        walls.add(new Rectangle(0, 670, 750, 20));   // Bottom

        // Center block (villain's wall)
        walls.add(new Rectangle(280, 280, 20, 80));
        walls.add(new Rectangle(280, 360, 120, 20));
        walls.add(new Rectangle(380, 280, 20, 80));

        // Top horizontal walls
        walls.add(new Rectangle(80, 60, 440, 20));
        walls.add(new Rectangle(520, 20, 20, 60));

        // Second row
        walls.add(new Rectangle(80, 120, 200, 20));
        walls.add(new Rectangle(320, 120, 250, 20));

        // Third row
        walls.add(new Rectangle(160, 200, 370, 20));

        // Fourth row
        walls.add(new Rectangle(400, 280, 120, 20));
        walls.add(new Rectangle(220, 280, 80, 20));

        // Left vertical walls
        walls.add(new Rectangle(80, 120, 20, 330));
        walls.add(new Rectangle(20, 120, 60, 20));
        walls.add(new Rectangle(20, 460, 80, 20));
        walls.add(new Rectangle(160, 120, 20, 350));
        walls.add(new Rectangle(220, 300, 20, 180));

        // Bottom walls
        walls.add(new Rectangle(20, 600, 300, 20));
        walls.add(new Rectangle(360, 600, 220, 20));
        walls.add(new Rectangle(360, 600, 20, 60));
        walls.add(new Rectangle(580, 600, 20, 60));
        walls.add(new Rectangle(80, 520, 520, 20));
        walls.add(new Rectangle(280, 460, 300, 20));
        walls.add(new Rectangle(440, 360, 80, 20));

        // Right vertical walls
        walls.add(new Rectangle(660, 20, 20, 200));
        walls.add(new Rectangle(660, 260, 20, 180));
        walls.add(new Rectangle(660, 480, 20, 200));
        walls.add(new Rectangle(580, 60, 20, 420));
        walls.add(new Rectangle(500, 380, 20, 80));
    }


    private void initializeDots() {
        dots = new ArrayList<>();
        int dotSize = 6;
        int gridSpacing = 40;

        // Align grid to maze layout
        for (int row = 0; row < 750 / gridSpacing; row++) {
            for (int col = 0; col < 750 / gridSpacing; col++) {
                int x = col * gridSpacing + gridSpacing / 2 - dotSize / 2;
                int y = row * gridSpacing + gridSpacing / 2 - dotSize / 2;

                Rectangle dotRect = new Rectangle(x, y, dotSize, dotSize);
                boolean collides = false;

                for (Rectangle wall : walls) {
                    if (wall.intersects(dotRect)) {
                        collides = true;
                        break;
                    }
                }

                if (!collides) {
                    dots.add(new Point(x, y));
                }
            }
        }
    }


//    private void initializeDots() {
//        dots = new ArrayList<>();
//        int dotSize = 6;
//        int gridSpacing = 40;
//        int panelWidth = 750;
//        int panelHeight = 750;
//
//        int xOffset = 20;
//        int yOffset = 20;
//
//        for (int y = yOffset; y < panelHeight - yOffset; y += gridSpacing) {
//            for (int x = xOffset; x < panelWidth - xOffset; x += gridSpacing) {
//                int dotX = x - dotSize / 2;
//                int dotY = y - dotSize / 2;
//                Rectangle dotRect = new Rectangle(dotX, dotY, dotSize, dotSize);
//
//                boolean collides = false;
//                for (Rectangle wall : walls) {
//                    if (wall.intersects(dotRect)) {
//                        collides = true;
//                        break;
//                    }
//                }
//
//                if (!collides) {
//                    dots.add(new Point(dotX, dotY));
//                }
//            }
//        }
//    }



    public boolean isWall(int x, int y) {
        Rectangle pacRect = new Rectangle(x, y, 20, 20);
        for (Rectangle wall : walls) {
            if (wall.intersects(pacRect)) {
                return true;
            }
        }
        return false;
    }
//
//    public void checkDotCollision(int x, int y) {
//        dots.removeIf(dot -> new Rectangle(dot.x, dot.y, 6, 6).intersects(new Rectangle(x, y, 20, 20)));
//    }

    public void checkDotCollision(int x, int y) {
        Rectangle pacRect = new Rectangle(x, y, 20, 20);
        dots.removeIf(dot -> {
            Rectangle dotRect = new Rectangle(dot.x, dot.y, 6, 6);
            if (pacRect.intersects(dotRect)) {
                score++;
                return true;
            }
            return false;
        });

        if (dots.isEmpty()) {
            gameWon = true;
            timer.stop();
        }
    }

//    @Override
//    public void paintComponent(Graphics g) {
//        super.paintComponent(g);
//        drawMaze(g);
//        drawDots(g);
//        pacman.draw(g);
//    }
    
    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawMaze(g);
        drawDots(g);
      
        pacman.draw(g);

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 20, 30);

        if (gameWon) {
            g.setFont(new Font("Arial", Font.BOLD, 40));
            g.setColor(Color.GREEN);
            g.drawString("You Win!", 300, 375);
        }
    }
    
   


    private void drawMaze(Graphics g) {
        g.setColor(Color.BLUE);
        for (Rectangle wall : walls) {
            g.fillRect(wall.x, wall.y, wall.width, wall.height);
        }
    }

    private void drawDots(Graphics g) {
        g.setColor(Color.WHITE);
        for (Point dot : dots) {
            g.fillOval(dot.x, dot.y, 6, 6);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        pacman.move();
        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        pacman.keyPressed(e);
    }

    @Override
    public void keyReleased(KeyEvent e) {
        pacman.keyReleased(e);
    }

    @Override
    public void keyTyped(KeyEvent e) {}
}
