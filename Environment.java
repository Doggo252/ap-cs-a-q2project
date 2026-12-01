import javax.swing.*;
import java.awt.*;

public class Environment{
    private int xCoordinate, yCoordinate;
	private boolean filled;
	private Color background, wall;
    //initialization constructor
    public Environment(int xCoordinate, int yCoordinate, boolean filled){
        this.xCoordinate = xCoordinate;
        this.yCoordinate = yCoordinate;
		this.filled = filled;
		background = new Color(8, 8, 30);
		wall = new Color(50, 80, 255);
    }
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
	public boolean getFilledTile(){
		if (filled){
			return true;
		}
		return false;
	}

    //draw environment tile
    private void drawEnvironment(Graphics g){
        if (filled){
			g.setColor(wall);
		}
		else{
			g.setColor(background);
		}
		g.fillRect(xCoordinate*50 - 50, yCoordinate*50 - 50, 50, 50);
    }
}