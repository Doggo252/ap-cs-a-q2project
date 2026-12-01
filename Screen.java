//graphics
import javax.swing.JPanel;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
//key listening
import java.awt.event.KeyListener;
import java.awt.event.KeyEvent;

public class Screen extends JPanel implements KeyListener {
    // instance variables
    private PacMan pacMan;

    // initialization constructor
    public Screen() {
        setFocusable(true);
        setLayout(null);

        // sets up keyListening, makes sure the window is focused
        this.requestFocusInWindow();
        this.addKeyListener(this);

        // instantiate/initialize object/variable
        pacMan = new PacMan(this);
    }

    // set the size of the JPanel container
    @Override
    public Dimension getPreferredSize() {
        return new Dimension(800, 800);
    }

    // draw the actual stuff
    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        pacMan.drawGame(g, g2d);
    }

    // do things when keys are pressed
    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == 27){ //escape
            pacMan.closeMenus();
        }
        if (e.getKeyCode() == 87){ //w (up, player 1)
            pacMan.movePlayer("up", 1);
        }
        if (e.getKeyCode() == 65){ //a (left, player 1)
            pacMan.movePlayer("left", 1);
        }
        if (e.getKeyCode() == 83){ //s (down, player 1)
            pacMan.movePlayer("down", 1);
        }
        if (e.getKeyCode() == 68){ //d (right, player 1)
            pacMan.movePlayer("right", 1);
        }
        if (e.getKeyCode() == 38){ //up arrow (up, player 2)
            pacMan.movePlayer("up", 2);
        }
        if (e.getKeyCode() == 37){ //left arrow (left, player 2)
            pacMan.movePlayer("left", 2);
        }
        if (e.getKeyCode() == 40){ //down arrow (down, player 2)
            pacMan.movePlayer("down", 2);
        }
        if (e.getKeyCode() == 39){ //right arrow (right, player 2)
            pacMan.movePlayer("right", 2);
        }

        repaint();
    }

    public void animate() {
        while(true){
            //pause for .01 second
            try {
                Thread.sleep(100);    // 10 milliseconds
            } catch(InterruptedException ex) {
                Thread.currentThread().interrupt();
            }
            
            // Add the code that "moves" your objects here. 
           pacMan.animate();
            
            /* Repaint the graphics drawn. You MUST have this in your code
              because each time an object is moved, the panel needs to 
              be updated. */
            repaint();
        }
    }

    // required keyListener interface methods
    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }
}