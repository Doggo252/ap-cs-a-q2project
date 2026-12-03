import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.*;
import javax.imageio.ImageIO;

public class Pellet{
    //instance variables
    private int x, y;
    private boolean filled;
    private BufferedImage pellet;
    //initialization constructor
    public Pellet(int x, int y, boolean filled){
        this.x = x;
        this.y = y;
		this.filled = filled;
        try {
            pellet = ImageIO.read(new File("pellet.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public boolean getFilledPelletTile(){
		if (filled){
			return true;
		}
		return false;
	}

    //draw pellet
    public void drawPellet(Graphics g){
        if (filled){
			g.drawImage(pellet, (x-1)*50, (y-1)*50, null);
		}
    }

    //animate
    public void animate(){
		while(true){
			//wait for .01 second
			try {
			    Thread.sleep(10);
			} catch(InterruptedException ex) {
			    Thread.currentThread().interrupt();
			}
			
			// Add move methods here
			
			//repaint the graphics drawn
			//repaint();
		}

	}
}