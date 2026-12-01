import java.awt.*;

public class Player{
    private int x, y, diameter, moveSpeed, size, score, pelletsCollected, ghostsEaten;
    private double startAngle, fillAngle;
    private boolean poweredUp, opening;
    private Color yellow;

    public Player(int x, int y){
        yellow = new Color(255, 214, 0);
        this.x = x;
        this.y = y;
        diameter = 40;
        moveSpeed = 5;
        startAngle = 36;
        fillAngle = 288;
        opening = true;
    }
    public void drawPlayer(Graphics g, Graphics2D g2d){
        g2d.setColor(yellow);
        g2d.fillArc(x, y, diameter, diameter, (int) startAngle, (int) fillAngle);
    }
    public void idleAnimation(){
        int amount = 15;
        if (startAngle >= 45){
            opening = false;
        }
        if (startAngle <= 0){
            opening = true;
        }
        if (opening){
            startAngle += amount;
            fillAngle -= (2 * amount);
        }
        else{
            startAngle -= amount;
            fillAngle += (2 * amount);
        }
    }
    public void moveUp(){
        y -= moveSpeed;
    }
    public void moveDown(){
        y += moveSpeed;
    }
    public void moveLeft(){
        x -= moveSpeed;
    }
    public void moveRight(){
        x += moveSpeed;
    }
    //public int[] getPos(){}
    //public int getScore(){}

}