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
        if (pacMan.isGameRunning()){
            pacMan.drawGameBackground(g, g2d);
            pacMan.drawPlayers(g, g2d);
        }
        else{
            pacMan.drawMenu(g, g2d);
        }
    }

    // do things when keys are pressed
    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == 27){
            pacMan.closeMenus();
        }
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