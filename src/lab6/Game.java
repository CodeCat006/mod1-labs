package lab6;

import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.util.Timer;
import javax.swing.*;

public class Game extends Canvas {

    public static void main(String[] args) {
        new Game();
    }

    // Create an array of 3 balls here later
    Shape[] balls = {
    	    
    		new Shape(10, 20, 30, 30, 2, 3, ShapeType.Oval, Color.ORANGE),
    		new Shape(100, 150, 40, 40, 4, 2, ShapeType.Rectangle, Color.GREEN),
    		new Shape(200, 50, 25, 25, 3, 5, ShapeType.RoundRectangle, Color.MAGENTA),
    		new Shape(50, 100, 30)
    };
    

    Game() {
        JFrame frame = new JFrame();
        this.setSize(400, 400);
        frame.add(this);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setVisible(true);
        
        Shape.setWorld(300, 300);

        Timer t = new Timer();
        TimerTask tt = new TimerTask() {
            @Override
            public void run() {
                draw();
            }
        };

        t.schedule(tt, 0, 50);

        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                t.cancel();
                tt.cancel();
            }
        });
    }

    public void draw() {
        for (Shape b : balls) {
        	b.move();
        }
        this.repaint();
    }

    public void paint(Graphics g) {
        g.setColor(Color.WHITE);
        g.fillRect(0, 0, Shape.worldW, Shape.worldH);
        
        for (Shape b : balls) {
        	g.setColor(b.getColor());
        	if (b.getShapeType() == ShapeType.Oval) {
        	    g.fillOval(b.x, b.y, b.w, b.h);
        	} else if (b.getShapeType() == ShapeType.Rectangle) {
        	g.fillRect(b.x,  b.y,  b.w,  b.h);
        	} else if (b.getShapeType() == ShapeType.ThreeDRectangle) {
            	g.fill3DRect(b.x, b.y, b.w, b.h, true);
            	} else if (b.getShapeType() == ShapeType.RoundRectangle) {
                	g.fillRoundRect(b.x, b.y, b.w, b.h, 15, 15);
            	} else if (b.getShapeType() == ShapeType.Arc) {
                	g.fillArc(b.x, b.y, b.w, b.h, 0, 270);
        }

            }
}
}