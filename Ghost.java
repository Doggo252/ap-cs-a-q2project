import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.*;
import javax.imageio.ImageIO;

public class Ghost{
    //instance variables
    private int x, y, closerPlayer;
    private String color, direction, closerPlayerHorizontalDirection, closerPlayerVerticalDirection;
    private BufferedImage blinky, inky, pinky, clyde;
    //initialization constructor
    public Ghost(int x, int y, String color){
        this.x = x;
        this.y = y;
        this.color = color;
        try {
            blinky = ImageIO.read(new File("images/ghostRed.png"));
            inky = ImageIO.read(new File("images/ghostCyan.png"));
            pinky = ImageIO.read(new File("images/ghostPink.png"));
            clyde = ImageIO.read(new File("images/ghostOrange.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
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

        //find which player is closer
        if ((Math.sqrt(Math.pow((playerGridX1 - ghostGridX), 2) + Math.pow((playerGridY1 - ghostGridY), 2))) < (Math.sqrt(Math.pow((playerGridX2 - ghostGridX), 2) + Math.pow((playerGridY2 - ghostGridY), 2)))){
            closerPlayer = 1;
        }
        else if ((Math.sqrt(Math.pow((playerGridX1 - ghostGridX), 2) + Math.pow((playerGridY1 - ghostGridY), 2))) > (Math.sqrt(Math.pow((playerGridX2 - ghostGridX), 2) + Math.pow((playerGridY2 - ghostGridY), 2)))){
            closerPlayer = 2;
        }
        else{
            closerPlayer = (int) (Math.random() * 2 + 1);
        }

        //find which direction the closer player is
        if (closerPlayer == 1){
            if (playerGridX1 < ghostGridX){
                closerPlayerHorizontalDirection = "left";
            }
            else if (playerGridX1 > ghostGridX){
                closerPlayerHorizontalDirection = "right";
            }
            else{
                closerPlayerHorizontalDirection = "same";
            }
            if (playerGridY1 < ghostGridY){
                closerPlayerVerticalDirection = "up";
            }
            else if (playerGridY1 > ghostGridY){
                closerPlayerVerticalDirection = "down";
            }
            else{
                closerPlayerVerticalDirection = "same";
            }
        }
        else if (closerPlayer == 2){

        }
        else{
            System.out.println("CLOSER PLAYER IS NOT WORKING");
        }
    }

    public void drawGhost(Graphics g){
        //draw ghost depending on which ghost it is
        if (color.equalsIgnoreCase("red")){
            g.drawImage(blinky, x, y, null);
        }
        else if (color.equalsIgnoreCase("cyan")){
            g.drawImage(inky, x, y, null);
        }
        else if (color.equalsIgnoreCase("pink")){
            g.drawImage(pinky, x, y, null);
        }
        else{
            g.drawImage(clyde, x, y, null);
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