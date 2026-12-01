import java.awt.*;

public class Player{
    private int x, y, diameter, moveSpeed, size, score, pelletsCollected, ghostsEaten;
    private double startAngle, fillAngle;
    private boolean poweredUp, opening;
    private Color yellow;
    private String direction;

    public Player(int x, int y){
        yellow = new Color(255, 214, 0);
        this.x = x;
        this.y = y;
        diameter = 40;
        moveSpeed = 5;
        startAngle = 36;
        fillAngle = 288;
        opening = true;
        direction = "right";
    }
    public void drawPlayer(Graphics g, Graphics2D g2d){
        g2d.setColor(yellow);
        g2d.fillArc(x, y, diameter, diameter, (int) startAngle, (int) fillAngle);
    }
    public void idleAnimation(){
        int amount = 15;
        if (direction.equals("right")){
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
    }

    public void movePlayer(){
        if (direction.equals("up")){
            y -= moveSpeed;
        }
        if (direction.equals("left")){
            x -= moveSpeed;
        }
        if (direction.equals("down")){
            y += moveSpeed;
        }
        if (direction.equals("right")){
            x += moveSpeed;
        }
        
    }

    public void moveUp(){
        direction = "up";
    }
    public void moveDown(){
        direction = "down";
    }
    public void moveLeft(){
        direction = "left";
    }
    public void moveRight(){
        direction = "right";
    }
    public int[] getPos(){
        int[] position = new int[] {x, y};
        return position;
    }
    //public int getScore(){}

}