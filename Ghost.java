import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.*;
import javax.imageio.ImageIO;

public class Ghost{
    //instance variables
    private int x, y, closerPlayer;
    private String color, closerPlayerHorizontalDirection, closerPlayerVerticalDirection;
    private String direction = "left";
    private BufferedImage blinky, inky, pinky, clyde;
    private boolean eaten, respawning, visible;
    private Stopwatch eatenTimer, respawnTimer, flashTimer;
    //initialization constructor
    public Ghost(int x, int y, String color){
        this.x = x;
        this.y = y;
        this.color = color;
        eaten = true;
        visible = false;
        respawning = true;
        //timers
        eatenTimer = new Stopwatch();
        respawnTimer = new Stopwatch();
        flashTimer = new Stopwatch();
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
    public void pathfind(int[] player1Pos, int[] player2Pos, String player1Direction, String player2Direction){
        int playerGridX1 = (player1Pos[0] + 25) / 50 + 1;
        int playerGridY1 = (player1Pos[1] + 25) / 50 + 1;
        int playerGridX2 = (player2Pos[0] + 25) / 50 + 1;
        int playerGridY2 = (player2Pos[1] + 25) / 50 + 1;

        int ghostGridX = x / 50 + 1;
        int ghostGridY = y / 50 + 1;

        double distance1 = Math.sqrt(Math.pow(playerGridX1 - ghostGridX, 2) + Math.pow(playerGridY1 - ghostGridY, 2));

        double distance2 = Math.sqrt(Math.pow(playerGridX2 - ghostGridX, 2) + Math.pow(playerGridY2 - ghostGridY, 2));

        if (distance1 < distance2){
            closerPlayer = 1;
        }
        else if (distance2 < distance1){
            closerPlayer = 2;
        }
        else{
            closerPlayer = (int) (Math.random() * 2) + 1;
        }

        int targetX;
        int targetY;

        if (closerPlayer == 1) {
            targetX = playerGridX1;
            targetY = playerGridY1;
        }
        else {
            targetX = playerGridX2;
            targetY = playerGridY2;
        }

        //blinky: directly chases the closest player
        if (color.equalsIgnoreCase("red")){
            // Uses the closest player's position
        }

        //pinky: targets a position ahead of the closest player
        else if (color.equalsIgnoreCase("pink")){
            String playerDirection;

            if (closerPlayer == 1){
                playerDirection = player1Direction;
            }
            else{
                playerDirection = player2Direction;
            }

            if (playerDirection.equals("up")){
                targetY -= 4;
            }
            else if (playerDirection.equals("down")){
                targetY += 4;
            }
            else if (playerDirection.equals("left")){
                targetX -= 4;
            }
            else if (playerDirection.equals("right")){
                targetX += 4;
            }
        }

        //inky: randomly switches between targeting either player
        else if (color.equalsIgnoreCase("cyan")){
            if (Math.random() < 0.5){
                targetX = playerGridX1;
                targetY = playerGridY1;
            }
            else{
                targetX = playerGridX2;
                targetY = playerGridY2;
            }
        }

        //clyde: normal behavior when far away and random behavior when close
        else if (color.equalsIgnoreCase("orange")){
            if (Math.min(distance1, distance2) < 5){
                targetX = ghostGridX + (int) (Math.random() * 9) - 4;
                targetY = ghostGridY + (int) (Math.random() * 9) - 4;
            }
        }

        //determine horizontal direction
        if (targetX < ghostGridX){
            closerPlayerHorizontalDirection = "left";
        }
        else if (targetX > ghostGridX){
            closerPlayerHorizontalDirection = "right";
        }
        else{
            closerPlayerHorizontalDirection = "same";
        }

        //determine vertical direction
        if (targetY < ghostGridY){
            closerPlayerVerticalDirection = "up";
        }
        else if (targetY > ghostGridY){
            closerPlayerVerticalDirection = "down";
        }
        else{
            closerPlayerVerticalDirection = "same";
        }
    }

    public void drawGhost(Graphics g){
        if (!eaten && visible){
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
    }
    //starts the timer when a ghost gets eaten
    public void ghostEaten(){
        eaten = true;
        eatenTimer.start();
    }

    //checks whether the ghost is eaten
    public boolean isActive(){
        return (!eaten && !respawning);
    }

    //getting eaten and respawning
    public void updateStatus(Environment[] environment, int player1X, int player1Y, int player2X, int player2Y){

        //respawn the ghost after 3 seconds
        if (eaten && eatenTimer.hasTimePassed(3)){
            int column, row;

            //find a random open tile that isn't occupied by a player
            do {
                column = (int) (Math.random() * 16) + 1;
                row = (int) (Math.random() * 16) + 1;
            } while (environment[(row - 1) * 16 + column - 1].getFilledTile() || (column == (player1X + 25) / 50 + 1 && row == (player1Y + 25) / 50 + 1) || (column == (player2X + 25) / 50 + 1 && row == (player2Y + 25) / 50 + 1));

            x = (column - 1) * 50;
            y = (row - 1) * 50;

            eaten = false;
            respawning = true;
            visible = true;

            respawnTimer.start();
            flashTimer.start();
        }

        //flash for 2 seconds before becoming active
        if (respawning){
            if (respawnTimer.hasTimePassed(2)){
                respawning = false;
                visible = true;
            }
            else if (flashTimer.hasTimePassed(0.15)){
                visible = !visible;
                flashTimer.start();
            }
        }
    }

    //resets the ghost's status when a new round starts
    public void resetState(){
        eaten = true;
        respawning = true;
        visible = false;
    }

    //get methods
    public int getX(){
    return x;
    }

    public int getY(){
        return y;
    }

    public String getDirection(){
        return direction;
    }
    
    public String getCloserPlayerHorizontalDirection(){
        return closerPlayerHorizontalDirection;
    }

    public String getCloserPlayerVerticalDirection(){
        return closerPlayerVerticalDirection;
    }

    //set methods
    public void setDirection(String direction){
        this.direction = direction;
    }

    public void setPos(int x, int y){
        this.x = x;
        this.y = y;
    }
}