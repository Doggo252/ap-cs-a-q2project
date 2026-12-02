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
	
	public boolean getFilledTile(){
		if (filled){
			return true;
		}
		return false;
	}

    //draw environment tile
    public void drawEnvironment(Graphics g){
        if (filled){
			g.setColor(wall);
		}
		else{
			g.setColor(background);
		}
		g.fillRect(xCoordinate*50 - 50, yCoordinate*50 - 50, 50, 50);
    }
}