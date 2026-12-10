import javax.swing.*;
import java.awt.*;

public class Ghost{
    //instance variables
    private int x, y;
    private String color, direction;
    //initialization constructor
    public Ghost(int x, int y, String color){
        this.x = x;
        this.y = y;
        this.color = color;
    }

    //move according to pathfinding
    public void moveGhost(){
        if (direction.equals("up")){
            y -= 1;
        }
        if (direction.equals("left")){
            x -= 1;
        }
        if (direction.equals("down")){
            y += 1;
        }
        if (direction.equals("right")){
            x += 1;
        }
    }
    //pathfind depending on the ghost behavior
    public void pathfind(int[] player1Pos, int[] player2Pos){
        int x1, y1, x2, y2;
		x1 = player1Pos[0];
		y1 = player1Pos[1];
		x2 = player2Pos[0];
		y2 = player2Pos[1];
        //determine the grid position of the player
        int playerGridX1 = (int) ((x1+25)/50 + 1);
		int playerGridY1 = (int) ((y1+25)/50 + 1);
		int playerGridX2 = (int) ((x2+25)/50 + 1);
		int playerGridY2 = (int) ((y2+25)/50 + 1);
        //determine the grid position of the ghost
		int ghostGridX = (int) ((x+25)/50 + 1);
		int ghostGridY = (int) ((y+25)/50 + 1);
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