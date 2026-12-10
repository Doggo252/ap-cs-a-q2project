import java.awt.*;

public class Player{
    private int x, y, diameter, score, pelletsCollected, fruitsCollected, ghostsEaten, wins, mouth, base, opacity;
    private double startAngle, fillAngle, moveSpeed, moveProgress;
    private boolean opening, big, alive, deadAnimationFinished;
    private Color color;
    private String direction, nextDirection, colorString;
    private Stopwatch bigTimer, deadAnimation;

    public Player(int x, int y, String color, String direction){
        opacity = 255;
        this.colorString = color;
        if (colorString.equalsIgnoreCase("yellow")){
            this.color = new Color(255, 214, 0, opacity);
        }
        else{
            this.color = new Color(5, 232, 252, opacity);
        }
        this.x = x;
        this.y = y;
        diameter = 50;
        moveSpeed = 3;
        moveProgress = 0;
        startAngle = 36;
        fillAngle = 288;
        opening = true;
        this.direction = direction;
        this.nextDirection = direction;
        pelletsCollected = 0;
        ghostsEaten = 0;
        big = false;
        bigTimer = new Stopwatch();
        deadAnimation = new Stopwatch();
        alive = true;
        deadAnimationFinished = false;
    }

    //draw the actual pacman
    public void drawPlayer(Graphics g, Graphics2D g2d){
        if (!deadAnimationFinished){
            g2d.setColor(color);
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
        if (alive && moveSpeed != 0){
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

    public int getPelletsCollected(){
        return pelletsCollected;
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

    public void checkBig(int round){
        //change the big time based off of the round
        int bigTime = 10 - (round - 1);
        //make sure it doesn't drop below 3
        if (bigTime < 3){
            bigTime = 3;
        }

        if (big){
            if (bigTimer.hasTimePassed(bigTime)){
                big = false;
                if (moveSpeed != 0){
                    moveSpeed = 3;
                }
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
        fruitsCollected++;
    }

    public int getFruitsCollected(){
        return fruitsCollected;
    }

    public void addWin(){
        wins++;
    }

    public int getWins(){
        return wins;
    }

    public void die(){
        if (alive){
            moveSpeed = 0;
            alive = false;
            deadAnimation.start();
            mouth = 0;
            startAngle = base + mouth;
            fillAngle = 360 - 2 * mouth;
        }
    }

    public void otherPlayerDied(){
        moveSpeed = 0;
    }

    public void deadAnimation(){
        if (!alive){
            if (deadAnimation.hasTimePassed(0.05)){
                if (opacity > 5){
                    opacity -= 10;
                    if (colorString.equalsIgnoreCase("yellow")){
                        color = new Color(255, 214, 0, opacity);
                    }
                    else{
                        color = new Color(5, 232, 252, opacity);
                    }
                    int amount = 7;
                    mouth += amount;
                    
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
                    deadAnimation.start();
                }
                else {
                    x = -100;
                    y = -100;
                    deadAnimationFinished = true;
                    
                }
            }
        }
    }

    public boolean isAlive(){
        return alive;
    }

    public boolean deadAnimationFinished(){
        return deadAnimationFinished;
    }

    public void restartGame(){
        moveSpeed = 3;
        alive = true;
        deadAnimationFinished = false;
        big = false;
        moveProgress = 0;
        startAngle = 36;
        fillAngle = 288;
        mouth = 0;
        opening = true;
        opacity = 255;
        if (colorString.equalsIgnoreCase("yellow")){
            this.color = new Color(255, 214, 0, opacity);
        }
        else{
            this.color = new Color(5, 232, 252, opacity);
        }
    }

    public void resetStats(){
        score = 0;
        pelletsCollected = 0;
        fruitsCollected = 0;
        ghostsEaten = 0;
        wins = 0;
    }

}