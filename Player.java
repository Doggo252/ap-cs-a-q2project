import java.awt.*;

public class Player{
    private int x, y, diameter, score, pelletsCollected, ghostsEaten, mouth, base;
    private double startAngle, fillAngle, moveSpeed, moveProgress;
    private boolean opening, big, alive;
    private Color color;
    private String direction, nextDirection;
    private Stopwatch bigTimer;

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
        moveSpeed = 3;
        moveProgress = 0;
        startAngle = 36;
        fillAngle = 288;
        opening = true;
        direction = "right";
        nextDirection = "right";
        pelletsCollected = 0;
        ghostsEaten = 0;
        big = false;
        bigTimer = new Stopwatch();
        alive = true;
    }

    //draw the actual pacman
    public void drawPlayer(Graphics g, Graphics2D g2d){
        g2d.setColor(color);
        if (alive){
            if (!big){
                g2d.fillArc(x, y, diameter, diameter, (int) startAngle, (int) fillAngle);
            }
            else{
                g2d.fillArc(x-25, y-25, diameter+50, diameter+50, (int) startAngle, (int) fillAngle);
            }
        }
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

    public void becomeBig(){
        big = true;
        moveSpeed = 3.5;
        moveProgress = 0;
        bigTimer.start();
    }

    public void checkBig(){
        if (big){
            if (bigTimer.hasTimePassed(10)){
                big = false;
                moveSpeed = 3;
                moveProgress = 0;
            }
        }
    }

    public boolean isBig(){
        return big;
    }

    public int getStepsThisTick(){
        int thisTick = (int) (moveProgress += moveSpeed);
        moveProgress -= thisTick;
        return thisTick;
    }

    public void addFruitCollected(){
        addScore(1);
    }

    public void die(){
        moveSpeed = 0;
        x = -100;
        y = -100;
        alive = false;
    }

}