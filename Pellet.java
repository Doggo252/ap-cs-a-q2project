import java.awt.*;
import java.awt.image.BufferedImage;

public class Pellet{
    //instance variables
    private int column, row;
    private boolean filled, big;
    private BufferedImage pellet, pelletBig;
    //initialization constructor
    public Pellet(int column, int row, boolean filled, boolean big, BufferedImage pellet, BufferedImage pelletBig){
        this.column = column;
        this.row = row;
		this.filled = filled;
        this.big = big;
        this.pellet = pellet;
        this.pelletBig = pelletBig;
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

    //return if the pellet is a big pellet
    public boolean isBig(){
        return big;
    }

}