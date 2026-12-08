import java.awt.*;

public class Player{
    private int x, y, diameter, moveSpeed, size, score, pelletsCollected, ghostsEaten, mouth, base;
    private double startAngle, fillAngle;
    private boolean poweredUp, opening;
    private Color color;
    private String direction, nextDirection;

    public Player(int x, int y, String color){
        if (color.equalsIgnoreCase("yellow")){
            this.color = new Color(255, 214, 0);
        }
        else{
            this.color = new Color(5, 232, 252);
        }
        this.x = x;
        this.y = y;
        diameter = 50;
        moveSpeed = 2;
        startAngle = 36;
        fillAngle = 288;
        opening = true;
        direction = "right";
        nextDirection = "right";
    }

    //draw the actual pacman
    public void drawPlayer(Graphics g, Graphics2D g2d){
        g2d.setColor(color);
        g2d.fillArc(x, y, diameter, diameter, (int) startAngle, (int) fillAngle);
    }

    //run the idle animation
    public void idleAnimation(){
        int amount = 15;
        if (opening){
            mouth += amount;
        }
        else {
            mouth -= amount;
        }
        if (mouth >= 45){
            opening = false;
        }
        if (mouth <= 0){
            opening = true;
        }
        
        if (direction.equals("right")){
            base = 0;
        }
        if (direction.equals("up")){
            base = 90;
        }
        if (direction.equals("left")){
            base = 180;
        }
        if (direction.equals("down")){
            base = 270;
        }

        startAngle = base + mouth;
        fillAngle = 360 - 2 * mouth;
    }

    //move the player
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

    //return player position
    public int[] getPos(){
        int[] position = new int[] {x, y};
        return position;
    }

    public void setPos(int x, int y){
        this.x = x;
        this.y = y;
    }

    //direction getters and setters
    public String getDirection(){
        return direction;
    }
    public void setDirection(String direction){
        this.direction = direction;
    }
    public String getNextDirection(){
        return nextDirection;
    }
    public void setNextDirection(String nextDirection){
        this.nextDirection = nextDirection;
    }

    public int getScore(){
        return score;
    }

    public void addScore(int amount){
        score += amount;
    }

    public void addPelletCollected(){
        pelletsCollected += 1;
    }

    public void addFruitCollected(){
        addScore(1);
    }

}