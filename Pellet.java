import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.*;
import javax.imageio.ImageIO;

public class Pellet{
    //instance variables
    private int column, row;
    private boolean filled, big;
    private BufferedImage pellet, pelletBig;
    //initialization constructor
    public Pellet(int column, int row, boolean filled, boolean big){
        this.column = column;
        this.row = row;
		this.filled = filled;
        this.big = big;
        try {
            pellet = ImageIO.read(new File("images/pellet.png"));
            pelletBig = ImageIO.read(new File("images/pelletBig.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public boolean getFilledPelletTile(){
		return filled;
	}

    //draw pellet
    public void drawPellet(Graphics g){
        if (filled){
            if (big){
                g.drawImage(pelletBig, (column-1)*50, (row-1)*50, null);
            }
            else {
                g.drawImage(pellet, (column-1)*50, (row-1)*50, null);
            }
			
		}
    }

    public int getColumn(){
        return column;
    }

    public int getRow(){
        return row;
    }

    public void pelletEaten(){
        filled = false;
    }

    public boolean isBig(){
        return big;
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