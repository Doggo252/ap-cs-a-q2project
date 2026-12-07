import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.*;
import javax.imageio.ImageIO;

public class Pellet{
    //instance variables
    private int column, row;
    private boolean filled, visible;
    private BufferedImage pellet;
    //initialization constructor
    public Pellet(int column, int row, boolean filled){
        this.column = column;
        this.row = row;
		this.filled = filled;
        visible = true;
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
        if (filled && visible){
			g.drawImage(pellet, (column-1)*50, (row-1)*50, null);
		}
    }

    public boolean getVisible(){
        return visible;
    }

    public int getColumn(){
        return column;
    }

    public int getRow(){
        return row;
    }

    public void pelletEaten(){
        visible = false;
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