package frame;

//import java.awt.Color;
//
////import javax.swing.JFrame;
////import javax.swing.JLabel;
////
////public class MyFirstJFrame {
////public static void main(String[] args) {
////JFrame frame = new JFrame("My First JFrame");
////JLabel label = new JLabel("Hello, JFrame!");
////frame.add(label);
////frame.setSize(1000, 1000);
////frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
////frame.setVisible(true);
////}
////}
//
////Java program to create frames 
////using association
//
////import javax.swing.*;
////public class MyFirstJFrame
////{
//// JFrame frame;
////
//// MyFirstJFrame()
//// {
////     // creating instance of JFrame with name "first way"
////     frame=new JFrame("first way");
////     
////     // creates instance of JButton
////     JButton button = new JButton("let's see");
////
////     button.setBounds(200, 150, 90, 50);
////     
////     // setting close operation
////     frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
////
////     // adds button in JFrame
////     frame.add(button);
////
////     // sets 500 width and 600 height
////     frame.setSize(500, 600);
////     
////     // uses no layout managers
////     frame.setLayout(null);
////     
////     // makes the frame visible
////     frame.setVisible(true);
//// }
//// 
//// public static void main(String[] args)
//// {
////     new MyFirstJFrame();
//// }
////}
//
////Java program to create a 
////frame using inheritance().
//
//import javax.swing.*;
//
////inheriting JFrame
//public class MyFirstJFrame extends JFrame
//{
// JFrame frame;
// MyFirstJFrame()
// {
//     setTitle("this is also a title");
//
//     // create button
//     JButton button = new JButton("click");
//     JPanel p= new JPanel();
//     button.setBounds(165, 135, 115, 55);
//     
//     // adding button on frame
//     add(button);
//     p.setBounds(1000,50, 250, 200);
//     p.setBackground(Color.PINK);
//     add(p);
//     // setting close operation
//     setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//
//     setSize(400, 500);
//     setLayout(null);
//     setVisible(true);
// }
// 
// public static void main(String[] args)
// {
//     new MyFirstJFrame();
// }
//}

//import javax.swing.*;
//import java.awt.*;
//import java.awt.event.*;
//
//public class MyFirstJFrame extends JFrame implements KeyListener, MouseListener {
//    private JLabel label;
//    private int yPosition = 100;
//    private int xPosition = 150;
//
//    public MyFirstJFrame() {
//        setTitle("Key and Mouse Listener Example");
//        setSize(400, 400);
//        setLayout(null);
//        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//
//        label = new JLabel("Move Me!");
//        label.setBounds(xPosition, yPosition, 100, 30);
//        add(label);
//
//        addKeyListener(this);
//        addMouseListener(this);
//        setFocusable(true);
//        setVisible(true);
//    }
//
//    // KeyListener methods
//    public void keyPressed(KeyEvent e) {
//        int key = e.getKeyCode();
//        if (key == KeyEvent.VK_DOWN) {
//            yPosition += 10;
//        } else if (key == KeyEvent.VK_UP) {
//            yPosition -= 10;
//        }
//        else if(key == KeyEvent.VK_LEFT) {
//        	xPosition -= 10;
//        }
//        else
//        	xPosition += 10;
//        label.setBounds(xPosition, yPosition, 100, 30);
//    }
//
//    public void keyReleased(KeyEvent e) {}
//    public void keyTyped(KeyEvent e) {}
//
//    // MouseListener methods
//    public void mouseClicked(MouseEvent e) {
//        label.setText("Mouse Clicked");
//    }
//
//    public void mousePressed(MouseEvent e) {}
//    public void mouseReleased(MouseEvent e) {}
//    public void mouseEntered(MouseEvent e) {
//        label.setText("Mouse Entered");
//    }
//
//    public void mouseExited(MouseEvent e) {
//        label.setText("Mouse Exited");
//    }
//
//    public static void main(String[] args) {
//        new MyFirstJFrame();
//    }
//}


import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MyFirstJFrame extends JFrame implements KeyListener, MouseListener, MouseMotionListener {
    private JLabel label;
    private int xPosition = 150;
    private int yPosition = 100;

    public MyFirstJFrame() {
        setTitle("Key and Mouse Motion Listener Example");
        setSize(400, 400);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        label = new JLabel("Move Me!");
        label.setBounds(xPosition, yPosition, 100, 30);
        add(label);

        addKeyListener(this);
        addMouseListener(this);
        addMouseMotionListener(this);
        setFocusable(true);
        setVisible(true);
    }

    // KeyListener methods
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        if (key == KeyEvent.VK_DOWN) {
            yPosition += 10;
        } else if (key == KeyEvent.VK_UP) {
            yPosition -= 10;
        }
        label.setBounds(xPosition, yPosition, 100, 30);
    }

    public void keyReleased(KeyEvent e) {}
    public void keyTyped(KeyEvent e) {}

    // MouseListener methods
    public void mouseClicked(MouseEvent e) {
        label.setText("Mouse Clicked");
    }

    public void mousePressed(MouseEvent e) {}
    public void mouseReleased(MouseEvent e) {}
    public void mouseEntered(MouseEvent e) {
        label.setText("Mouse Entered");
    }

    public void mouseExited(MouseEvent e) {
        label.setText("Mouse Exited");
    }

    // MouseMotionListener methods
    public void mouseMoved(MouseEvent e) {
        xPosition = e.getX();
        yPosition = e.getY();
        label.setBounds(xPosition, yPosition, 100, 30);
        label.setText("Mouse at (" + xPosition + ", " + yPosition + ")");
    }

    public void mouseDragged(MouseEvent e) {}

    public static void main(String[] args) {
        new MyFirstJFrame();
    }
}
