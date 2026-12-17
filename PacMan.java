//graphics
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.*;
import javax.imageio.ImageIO;



public class PacMan {
	//custom classes
	private Environment[] environment;
	private Pellet[] pellets;
	private Menu menu;
	private Player player1, player2;
	private Ghost blinky, pinky, inky, clyde;	
	private Fruit fruit;
	private Stopwatch animationTimer, moveTimer, fruitTimer;
	private BufferedImage gameMap, pellet, pelletBig;
	//primitives
	private int round;
	private boolean gameRunning, fruitActive;
	
	
	//constructor
	public PacMan(Screen screen) {
		//start the players facing each other
		player1 = new Player(50, 300, "yellow", "right");
		player2 = new Player(700, 300, "blue", "left");
		//create ghosts
		blinky = new Ghost(400, 400, "red");
		pinky = new Ghost(400, 400, "pink");
		inky = new Ghost(400, 400, "cyan");
		clyde = new Ghost(400, 400, "orange");
		//create the menu, pass startRound for menu to start game, players for statistics
		menu = new Menu(screen, this::startRound, player1, player2);
		//start with game not running
		gameRunning = false;
		//round 0 (increments when game starts)
		round = 0;
		//environment and pellets
		environment = new Environment[256];
		pellets = new Pellet[256];
		createEnvironment();
		//load the game map, pellets
		try {
            gameMap = ImageIO.read(new File("images/maze.png"));
            pellet = ImageIO.read(new File("images/pellet.png"));
            pelletBig = ImageIO.read(new File("images/pelletBig.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
		
		//animation, move, and fruit timers
		animationTimer = new Stopwatch();
        moveTimer = new Stopwatch();
		fruitTimer = new Stopwatch();

	}

	public void animate() {
		//open close mouth animation
		if (animationTimer.hasTimePassed(0.05)){
			player1.idleAnimation();
			player2.idleAnimation();
			animationTimer.start();
		}

		//dying away animation
		player1.deadAnimation();
		player2.deadAnimation();
	}

	public void update(){
		//updates every move tick
		if (moveTimer.hasTimePassed(0.016)){
			//updates only while game is running
			if (gameRunning){

				//sound updates
				player1.update();
				player2.update();

				//[START MOVE LOGIC]

				int x1 = player1.getPos()[0];
				int y1 = player1.getPos()[1];
				String currentDirection1 = player1.getDirection();
				String nextDirection1 = player1.getNextDirection();
				int x2 = player2.getPos()[0];
				int y2 = player2.getPos()[1];
				String currentDirection2 = player2.getDirection();
				String nextDirection2 = player2.getNextDirection();
				int p1Steps = player1.getStepsThisTick();
				int p2Steps = player2.getStepsThisTick();
				int fruitSpawnTime;
				for (int i = 0; i < p1Steps; i++){
					x1 = player1.getPos()[0];
					y1 = player1.getPos()[1];
					currentDirection1 = player1.getDirection();
					nextDirection1 = player1.getNextDirection();

					//if the player can move in their buffered direction, change that to their current direction
					if (allowMovement(1, nextDirection1)){
						player1.setDirection(nextDirection1);
					}
					currentDirection1 = player1.getDirection();
					//move the player in their current direction if they're allowed to
					if (allowMovement(1, currentDirection1)){
						player1.movePlayer();
					}

					//off screen checks for each player
					if (x1 == 0 && currentDirection1.equals("left")){
						player1.setPos(750, y1);
					}
					if (x1 == 750 && currentDirection1.equals("right")){
						player1.setPos(0, y1);
					}
					if (y1 == 0 && currentDirection1.equals("up")){
						player1.setPos(x1, 750);
					}
					if (y1 == 750 && currentDirection1.equals("down")){
						player1.setPos(x1, 0);
					}
				}

				for (int i = 0; i < p2Steps; i++){
					x2 = player2.getPos()[0];
					y2 = player2.getPos()[1];
					currentDirection2 = player2.getDirection();
					nextDirection2 = player2.getNextDirection();

					//if the player can move in their buffered direction, change that to their current direction
					if (allowMovement(2, nextDirection2)){
						player2.setDirection(nextDirection2);
					}
					currentDirection2 = player2.getDirection();
					//move the player in their current direction if they're allowed to
					if (allowMovement(2, currentDirection2)){
						player2.movePlayer();
					}
					//off screen checks for each player
					if (x2 == 0 && currentDirection2.equals("left")){
						player2.setPos(750, y2);
					}
					if (x2 == 750 && currentDirection2.equals("right")){
						player2.setPos(0, y2);
					}
					if (y2 == 0 && currentDirection2.equals("up")){
						player2.setPos(x2, 750);
					}
					if (y2 == 750 && currentDirection2.equals("down")){
						player2.setPos(x2, 0);
					}
				}

				moveTimer.start();
				
				if (player1.isAlive() && player2.isAlive()){
					updateGhosts();
				}

				//[END MOVE LOGIC]
				
				//change fruit time based on the round
				fruitSpawnTime = 12 - (round - 1);
				//make sure it doesn't go below 4
				if (fruitSpawnTime < 4){
    				fruitSpawnTime = 4;
				}

				//spawn fruit based on timer
				if (fruitTimer.hasTimePassed(fruitSpawnTime)){
    				spawnFruit();
    				fruitTimer.start();
				}

				//fruit-player collision
				if (fruitActive){
					checkCollisionFruit(fruit);
				}

				//redraw pellets when all are eaten
				int numFilled = 0;
				for (Pellet each : pellets){
					if (each.getFilledPelletTile()){
						numFilled += 1;
					}
				}
				if (numFilled == 0){
					createPelletFormation();
				}

				//check player-pellet collision
				checkCollisionPellet(pellets);

				//check player-player collision
				if (player1.isAlive() && player2.isAlive()){
					checkCollisionPlayers();
					checkCollisionGhosts();
				}

				//check if players are big, time is based on which round we are in
				player1.checkBig(round);
				player2.checkBig(round);
				
				
				//dead animation game updates
				if (((player1.deadAnimationFinished()) || (player2.deadAnimationFinished())) && ((player2.getScore() >= 25) || (player1.getScore() >= 25))){
					gameRunning = false;
					menu.gameOver();
					round = 0;
				}
				else if (player1.deadAnimationFinished()){
					gameRunning = false;
					menu.endScreen(1);
				}
				else if (player2.deadAnimationFinished()){
					gameRunning = false;
					menu.endScreen(2);
				}
			}
		}
	}

	private void checkCollisionPlayers(){
		//find the radius and center of players
		int x1center = player1.getPos()[0] + 25;
		int y1center = player1.getPos()[1] + 25;
		int x2center = player2.getPos()[0] + 25;
		int y2center = player2.getPos()[1] + 25;
		int radius1, radius2;

		//set radius based on if player is big
		if (player1.isBig()){
			radius1 = 50;
		}
		else{
			radius1 = 25;
		}

		if (player2.isBig()){
			radius2 = 50;
		}
		else{
			radius2 = 25;
		}

		//calculate the distance at which players would be touching with some slack
		int touchingDistance = (int) (Math.pow(radius1 + radius2, 2));
		if (touchingDistance == 2500){
			touchingDistance = 2000;
		}
		else {
			touchingDistance -= 1500;
		}

		//calculate the current distance between players
		int distanceBetweenPlayers = (int) (Math.pow(x1center - x2center, 2)) + (int) (Math.pow(y1center - y2center, 2));
		
		//apply correct collision logic based on player sizes
		if (distanceBetweenPlayers < touchingDistance){
			if (player1.isBig() && player2.isBig()){
				bouncePlayers(x1center, y1center, x2center, y2center);
			}
			else if (player1.isBig()){
				player2.die();
				player1.otherPlayerDied();
				player1.addScore(4);
				player1.addWin();
			}
			else if (player2.isBig()){
				player1.die();
				player2.otherPlayerDied();
				player2.addScore(4);
				player2.addWin();
			}
			else{
				bouncePlayers(x1center, y1center, x2center, y2center);
			}
		}
	}

	//makes players face opposite directions if they touch each other
	private void bouncePlayers(int x1center, int y1center, int x2center, int y2center){
		if ((player1.getDirection().equals("right")) && (x1center < x2center)){
			player1.setNextDirection("left");
		}
		else if ((player1.getDirection().equals("left")) && (x1center > x2center)){
			player1.setNextDirection("right");
		}
		else if ((player1.getDirection().equals("down")) && (y1center < y2center)){
			player1.setNextDirection("up");
		}
		else if ((player1.getDirection().equals("up")) && (y1center > y2center)){
			player1.setNextDirection("down");
		}
		if ((player2.getDirection().equals("right")) && (x1center > x2center)){
			player2.setNextDirection("left");
		}
		else if ((player2.getDirection().equals("left")) && (x1center < x2center)){
			player2.setNextDirection("right");
		}
		else if ((player2.getDirection().equals("down")) && (y1center > y2center)){
			player2.setNextDirection("up");
		}
		else if ((player2.getDirection().equals("up")) && (y1center < y2center)){
			player2.setNextDirection("down");
		}
	}

		private void checkCollisionGhosts(){
		//find the center of ghosts
		int blinkyCenterX = blinky.getX() + 25;
		int blinkyCenterY = blinky.getY() + 25;
		int inkyCenterX = inky.getX() + 25;
		int inkyCenterY = inky.getY() + 25;
		int pinkyCenterX = pinky.getX() + 25;
		int pinkyCenterY = pinky.getY() + 25;
		int clydeCenterX = clyde.getX() + 25;
		int clydeCenterY = clyde.getY() + 25;
		//find the radius and center of players
		int x1center = player1.getPos()[0] + 25;
		int y1center = player1.getPos()[1] + 25;
		int x2center = player2.getPos()[0] + 25;
		int y2center = player2.getPos()[1] + 25;
		int radius1, radius2;


		//set radius based on if player is big
		if (player1.isBig()){
			radius1 = 50;
		}
		else{
			radius1 = 25;
		}

		if (player2.isBig()){
			radius2 = 50;
		}
		else{
			radius2 = 25;
		}

		//calculate the distance at which player 1 would be touching a ghost
		int touchingDistance1 = (int) (Math.pow(radius1 + 25, 2));
		if (touchingDistance1 == 2500){
			touchingDistance1 = 2000;
		}
		else {
			touchingDistance1 -= 1500;
		}
		//calculate the distance at which player 2 would be touching a ghost
		int touchingDistance2 = (int) (Math.pow(radius2 + 25, 2));
		if (touchingDistance2 == 2500){
			touchingDistance2 = 2000;
		}
		else {
			touchingDistance2 -= 1500;
		}

		String closestGhost = "";
		//calculate the current distance between player 1 and each ghost
		int distanceFromGhost1 = 999999;
		if (blinky.isActive()){
			closestGhost = "blinky";
			distanceFromGhost1 = (int) (Math.pow(x1center - blinkyCenterX, 2)) + (int) (Math.pow(y1center - blinkyCenterY, 2));
		}
		if (((int) (Math.pow(x1center - inkyCenterX, 2)) + (int) (Math.pow(y1center - inkyCenterY, 2)) < distanceFromGhost1) && inky.isActive()){
			distanceFromGhost1 = (int) (Math.pow(x1center - inkyCenterX, 2)) + (int) (Math.pow(y1center - inkyCenterY, 2));
			closestGhost = "inky";
		}
		if (((int) (Math.pow(x1center - pinkyCenterX, 2)) + (int) (Math.pow(y1center - pinkyCenterY, 2)) < distanceFromGhost1) && pinky.isActive()){
			distanceFromGhost1 = (int) (Math.pow(x1center - pinkyCenterX, 2)) + (int) (Math.pow(y1center - pinkyCenterY, 2));
			closestGhost = "pinky";
		}
		if (((int) (Math.pow(x1center - clydeCenterX, 2)) + (int) (Math.pow(y1center - clydeCenterY, 2)) < distanceFromGhost1) && clyde.isActive()){
			distanceFromGhost1 = (int) (Math.pow(x1center - clydeCenterX, 2)) + (int) (Math.pow(y1center - clydeCenterY, 2));
			closestGhost = "clyde";
		}

		//check if closest ghost is alive
		boolean ghostActive;
		if (closestGhost.equalsIgnoreCase("blinky")){
			ghostActive = blinky.isActive();
		}
		else if (closestGhost.equalsIgnoreCase("inky")){
			ghostActive = inky.isActive();
		}
		else if (closestGhost.equalsIgnoreCase("pinky")){
			ghostActive = pinky.isActive();
		}
		else{
			ghostActive = clyde.isActive();
		}
		
		//apply correct collision logic based on player 1 size
		if (distanceFromGhost1 < touchingDistance1 && ghostActive){
			if (player1.isBig()){
				player1.addGhostEaten();
				if (closestGhost.equalsIgnoreCase("blinky")){
					blinky.ghostEaten();
				}
				else if (closestGhost.equalsIgnoreCase("inky")){
					inky.ghostEaten();
				}
				else if (closestGhost.equalsIgnoreCase("pinky")){
					pinky.ghostEaten();
				}
				else{
					clyde.ghostEaten();
				}
			}
			else{
				player1.die();
				player2.otherPlayerDied();
				player2.addScore(3);
				player2.addWin();
			}
		}

		//calculate the current distance between player 2 and each ghost
		int distanceFromGhost2 = 999999;
		if (blinky.isActive()){
			distanceFromGhost2 = (int) (Math.pow(x2center - blinkyCenterX, 2)) + (int) (Math.pow(y2center - blinkyCenterY, 2));
			closestGhost = "blinky";
		}
		if (((int) (Math.pow(x2center - inkyCenterX, 2)) + (int) (Math.pow(y2center - inkyCenterY, 2)) < distanceFromGhost2) && inky.isActive()){
			distanceFromGhost2 = (int) (Math.pow(x2center - inkyCenterX, 2)) + (int) (Math.pow(y2center - inkyCenterY, 2));
			closestGhost = "inky";
		}
		if (((int) (Math.pow(x2center - pinkyCenterX, 2)) + (int) (Math.pow(y2center - pinkyCenterY, 2)) < distanceFromGhost2) && pinky.isActive()){
			distanceFromGhost2 = (int) (Math.pow(x2center - pinkyCenterX, 2)) + (int) (Math.pow(y2center - pinkyCenterY, 2));
			closestGhost = "pinky";
		}
		if (((int) (Math.pow(x2center - clydeCenterX, 2)) + (int) (Math.pow(y2center - clydeCenterY, 2)) < distanceFromGhost2) && clyde.isActive()){
			distanceFromGhost2 = (int) (Math.pow(x2center - clydeCenterX, 2)) + (int) (Math.pow(y2center - clydeCenterY, 2));
			closestGhost = "clyde";
		}

		//check if closest ghost is alive
		if (closestGhost.equalsIgnoreCase("blinky")){
			ghostActive = blinky.isActive();
		}
		else if (closestGhost.equalsIgnoreCase("inky")){
			ghostActive = inky.isActive();
		}
		else if (closestGhost.equalsIgnoreCase("pinky")){
			ghostActive = pinky.isActive();
		}
		else{
			ghostActive = clyde.isActive();
		}
		
		
		if (player1.isAlive()){
			//apply correct collision logic based on player 2 size
			if (distanceFromGhost2 < touchingDistance2 && ghostActive){
				if (player2.isBig()){
					player2.addGhostEaten();
					if (closestGhost.equalsIgnoreCase("blinky")){
						blinky.ghostEaten();
					}
					else if (closestGhost.equalsIgnoreCase("inky")){
						inky.ghostEaten();
					}
					else if (closestGhost.equalsIgnoreCase("pinky")){
						pinky.ghostEaten();
					}
					else{
						clyde.ghostEaten();
					}
				}
				else{
					player2.die();
					player1.otherPlayerDied();
					player1.addScore(3);
					player1.addWin();
				}
			}
		}
	}

	//reset all the variables and directions and timers for starting a new round
	public void startRound() {
		//animation/move/fruit timers
		animationTimer.start();
		moveTimer.start();
		fruitTimer.start();
		fruitActive = false;
		
		//player positions and directions
		player1.restartGame();
		player2.restartGame();
		player1.setPos(50, 300);
		player2.setPos(700, 300);
		player1.setDirection("right");
		player1.setNextDirection("right");
		player2.setDirection("left");
		player2.setNextDirection("left");

		//reset ghost positions and directions
		blinky.setDirection("left");
		pinky.setDirection("up");
		inky.setDirection("right");
		clyde.setDirection("down");
		blinky.resetState();
		pinky.resetState();
		inky.resetState();
		clyde.resetState();

		//environment and pellets
		createEnvironment();
		createPelletFormation();
		
		//game running and rounds
		gameRunning = true;
		round++;
		System.out.println("Round " + round + " started");
	}


	//draw the players (if they are big draw them bigger)
	private void drawPlayers(Graphics g, Graphics2D g2d) {
		if (player1.isBig()){
			player2.drawPlayer(g, g2d);
			player1.drawPlayer(g, g2d);
		}
		else {
			player1.drawPlayer(g, g2d);
			player2.drawPlayer(g, g2d);
		}
		
	}

	//draw the game
	public void drawGame(Graphics g, Graphics2D g2d) {
		if (gameRunning) {
			//draw game map
			g.drawImage(gameMap, 0, 0, null);
			//draw pellets
			for (Pellet each : pellets){
				each.drawPellet(g);
			}
			//draw fruits
			if (fruitActive == true){
				fruit.drawFruit(g);
			}
			//draw the ghosts
			blinky.drawGhost(g);
			pinky.drawGhost(g);
			inky.drawGhost(g);
			clyde.drawGhost(g);
			//draw players on top
			drawPlayers(g, g2d);
		} else {
			//draw menu if game not running
			menu.drawMenu(g, g2d);
		}
	}

	//called when escape key is pressed
	public void closeMenus() {
		menu.closeMenus();
	}


	private void createEnvironment() {
		int x = 1;
		int[] map = new int[256];
		int column = 1;
		int row = 1;
		boolean tileFilled;

		//create a map to loop through
		map = new int[]{
			x,x,x,x,x,0,x,x,x,x,0,x,x,x,x,x,    
			x,x,x,x,x,0,x,x,x,x,0,x,x,x,x,x,    
			x,x,x,x,x,0,x,x,x,x,0,x,x,x,x,x,    
			x,x,x,x,x,0,0,0,0,0,0,x,x,x,x,x,    
			0,0,0,0,0,0,x,0,x,x,0,0,0,0,0,0,    
			x,x,0,x,x,0,x,0,x,x,0,x,x,0,x,x,    
			0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,
			x,0,x,x,x,0,x,x,x,x,0,x,x,x,0,x,
			x,0,x,x,x,0,x,x,x,x,0,x,x,x,0,x,
			0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,
			x,x,0,x,x,0,x,x,0,x,0,x,x,0,x,x,
			0,0,0,0,0,0,x,x,0,x,0,0,0,0,0,0,    
			x,x,x,x,x,0,0,0,0,0,0,x,x,x,x,x,  
			x,x,x,x,x,0,x,x,x,x,0,x,x,x,x,x, 
			x,x,x,x,x,0,x,x,x,x,0,x,x,x,x,x, 
			x,x,x,x,x,0,x,x,x,x,0,x,x,x,x,x, 
		};
		
		//create environment objects based on the amp
		for (int i = 0; i < map.length; i++){
			if (map[i] == 1){
				tileFilled = true;
			}
			else{
				tileFilled = false;
			}
			environment[i] = new Environment(column, row, tileFilled);
			if (column >= 16){
				column = 0;
				row++;
			}
			column++;
		}
		row = 1;
		column = 1;
		
	}

	//movement and buffered movement
	private boolean allowMovement(int player, String direction){
		//get current attributes of the player
		int x, y;
		String currentDirection;
		if (player == 1){
			x = player1.getPos()[0];
			y = player1.getPos()[1];
			currentDirection = player1.getDirection();
		}
		else{
			x = player2.getPos()[0];
			y = player2.getPos()[1];
			currentDirection = player2.getDirection();
		}

		//calculate which grid the player is in
		int playerGridX = (int) (x/50 + 1);
		int playerGridY = (int) (y/50 + 1);

		//player not lined up with a square, they're only allowed to move along the same axis
		if (x % 50 != 0 || y % 50 != 0){ 
			if (currentDirection.equals("up")){
				if (direction.equals("up") || direction.equals("down")){
					return true;
				}
			}
			else if (currentDirection.equals("down")){
				if (direction.equals("up") || direction.equals("down")){
					return true;
				}
			}
			else if (currentDirection.equals("left")){
				if (direction.equals("left") || direction.equals("right")){
					return true;
				}
			}
			else if (currentDirection.equals("right")){
				if (direction.equals("left") || direction.equals("right")){
					return true;
				}
			}
			return false;
		}

		//calculate the next square the player is going to be in
		if (direction.equals("left")){
			playerGridX -= 1;
		}
		else if (direction.equals("right")){
			playerGridX += 1;
		}
		else if (direction.equals("up")){
			playerGridY -= 1;
		}
		else if (direction.equals("down")){
			playerGridY += 1;
		}

		//check for index out of bounds, currently stops player from moving
		if (playerGridX < 1 || playerGridY < 1  || playerGridX > 16 || playerGridY > 16){
			return false;
		}

		//do the final check to see if the tile is a wall
		return (!environment[((playerGridY-1)*16) + (playerGridX-1)].getFilledTile());
	}

	//when the player presses a key, set their next direction to that
	public void movePlayer(String direction, int player){
		if (player == 1){
			player1.setNextDirection(direction);
		}
		else if (player == 2){
			player2.setNextDirection(direction);
		}
	}

	//draw pellets (4 random formations)
	private void createPelletFormation(){
		int x = 1;
		int[] pelletMap = new int[256];
		int formation = (int) (Math.random() * 4 + 1);
		boolean pelletInTile;
		int column = 1;
		int row = 1;

		if (formation == 1){
			pelletMap = new int[]{
				0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,    
				0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,    
				0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,    
				0,0,0,0,0,0,x,x,x,x,0,0,0,0,0,0,    
				0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,    
				0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,    
				0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,
				0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,    
				0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,    
				0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,
				0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,    
				0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,    
				0,0,0,0,0,0,x,x,x,x,0,0,0,0,0,0, 
				0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,    
				0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,    
				0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0, 
			};
		}
		else if (formation == 2){
			pelletMap = new int[]{
				0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,    
				0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,    
				0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,    
				0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,   
				0,0,0,0,0,x,0,0,0,0,x,0,0,0,0,0,    
				0,0,0,0,0,x,0,0,0,0,x,0,0,0,0,0,    
				0,x,x,x,x,x,0,0,0,0,x,x,x,x,x,0,
				0,x,0,0,0,0,0,0,0,0,0,0,0,0,x,0, 
				0,x,0,0,0,0,0,0,0,0,0,0,0,0,x,0,    
				0,x,x,x,x,x,0,0,0,0,x,x,x,x,x,0,    
				0,0,0,0,0,x,0,0,0,0,x,0,0,0,0,0,
				0,0,0,0,0,x,0,0,0,0,x,0,0,0,0,0,    
				0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,    
				0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0, 
				0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,    
				0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,    
			};
		}
		else if (formation == 3){
			pelletMap = new int[]{
				0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,    
				0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,    
				0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,    
				0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,    
				0,0,x,x,x,x,0,0,0,0,x,x,x,x,0,0,    
				0,0,0,0,0,x,0,0,0,0,x,0,0,0,0,0,    
				0,0,0,0,0,x,0,0,0,0,x,0,0,0,0,0,
				0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,    
				0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,    
				0,0,0,0,0,x,0,0,0,0,x,0,0,0,0,0,
				0,0,0,0,0,x,0,0,0,0,x,0,0,0,0,0,    
				0,0,x,x,x,x,0,0,0,0,x,x,x,x,0,0,    
				0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,
				0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,    
				0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,    
				0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,     
			};
		}
		else{
			pelletMap = new int[]{
				0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,    
				0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,    
				0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,    
				0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,   
				0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,    
				0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,    
				0,x,x,x,x,x,0,0,0,0,x,x,x,x,x,0,
				0,x,0,0,0,0,0,0,0,0,0,0,0,0,x,0, 
				0,x,0,0,0,0,0,0,0,0,0,0,0,0,x,0,    
				0,x,x,x,x,x,0,0,0,0,x,x,x,x,x,0,    
				0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,
				0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,    
				0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,    
				0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0, 
				0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,    
				0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,     
			};
		}

		//find a random pellet to replace with a big 
		int filledCount = 0;

		for (int i = 0; i < pelletMap.length; i++){
			if (pelletMap[i] == 1){
				filledCount++;
			}
		}

		int bigPowerUpRandom = (int) (Math.random() * filledCount + 1);
		filledCount = 0;
		boolean big = false;

		//draw pellets
		for (int i = 0; i < pelletMap.length; i++){
			if (pelletMap[i] == 1){
				pelletInTile = true;
				filledCount++;
				if (filledCount == bigPowerUpRandom){
					big = true;
				}
				else{
					big = false;
				}
			}
			else{
				pelletInTile = false;
			}
			pellets[i] = new Pellet(column, row, pelletInTile, big, pellet, pelletBig);
			if (column >= 16){
				column = 0;
				row++;
			}
			column++;
		}
		row = 1;
		column = 1;
	}

	//pellet collision
	private void checkCollisionPellet(Pellet[] pellets){
		//get current attributes of the player
		int x1, y1, x2, y2;
		x1 = player1.getPos()[0];
		y1 = player1.getPos()[1];
		x2 = player2.getPos()[0];
		y2 = player2.getPos()[1];

		//calculate which grid the player is in
		int playerGridX1 = (int) ((x1+25)/50 + 1);
		int playerGridY1 = (int) ((y1+25)/50 + 1);
		int playerGridX2 = (int) ((x2+25)/50 + 1);
		int playerGridY2 = (int) ((y2+25)/50 + 1);
		for (Pellet each : pellets){
			int pelletGridX = each.getColumn();
			int pelletGridY = each.getRow();
			if (each.getFilledPelletTile()){
				if ((playerGridX1 == pelletGridX) && (playerGridY1 == pelletGridY)){
					each.pelletEaten();
					player1.addPelletCollected();
					if (each.isBig()){
						player1.becomeBig();
					}
				}
				else if ((playerGridX2 == pelletGridX) && (playerGridY2 == pelletGridY)){
					each.pelletEaten();
					player2.addPelletCollected();
					if (each.isBig()){
						player2.becomeBig();
					}
				}
			}
		}
	}

	
	//spawns a fruit in a random place
	private void spawnFruit(){
		int column;
		int row;
		do {
			column = (int) ((Math.random()) * 16 + 1);
			row = (int) ((Math.random()) * 16 + 1);	
		//make sure it doesn't spawn in a wall
		} while (environment[((row - 1) * 16) + (column - 1)].getFilledTile() || 
		//make sure it doesn't spawn in a 3x3 square around the player
		(((player1.getPos()[0]+25)/50) + 1) == column || 
		(((player1.getPos()[0]+25)/50) + 1) == column - 1 || 
		(((player1.getPos()[0]+25)/50) + 1) == column + 1 || 
		(((player1.getPos()[1]+25)/50) + 1) == row || 
		(((player1.getPos()[1]+25)/50) + 1) == row - 1 || 
		(((player1.getPos()[1]+25)/50) + 1) == row + 1 || 
		//player 2`
		(((player2.getPos()[0]+25)/50) + 1) == column || 
		(((player2.getPos()[0]+25)/50) + 1) == column - 1 || 
		(((player2.getPos()[0]+25)/50) + 1) == column + 1 || 
		(((player2.getPos()[1]+25)/50) + 1) == row || 
		(((player2.getPos()[1]+25)/50) + 1) == row - 1 || 
		(((player2.getPos()[1]+25)/50) + 1) == row + 1);
		if (!fruitActive){
			fruit = new Fruit(column, row);
		}
		fruitActive = true;
	}

	//fruit collision
	private void checkCollisionFruit(Fruit fruit){
		//get current attributes of the player
		int x1, y1, x2, y2;
		x1 = player1.getPos()[0];
		y1 = player1.getPos()[1];
		x2 = player2.getPos()[0];
		y2 = player2.getPos()[1];

		//calculate which grid the player is in
		int playerGridX1 = (int) ((x1+25)/50 + 1);
		int playerGridY1 = (int) ((y1+25)/50 + 1);
		int playerGridX2 = (int) ((x2+25)/50 + 1);
		int playerGridY2 = (int) ((y2+25)/50 + 1);
		int fruitGridX = fruit.getColumn();
		int fruitGridY = fruit.getRow();
		if ((playerGridX1 == fruitGridX) && (playerGridY1 == fruitGridY)){
			fruit.fruitEaten();
			fruitActive = false;
			player1.addFruitCollected();
			createPelletFormation();
		}
		else if ((playerGridX2 == fruitGridX) && (playerGridY2 == fruitGridY)){
			fruit.fruitEaten();
			fruitActive = false;
			player2.addFruitCollected();
			createPelletFormation();
		}
	}	

	private void updateGhosts(){
		int[] player1Pos = player1.getPos();
		int[] player2Pos = player2.getPos();

		//update each ghost
		Ghost[] ghosts = {blinky, pinky, inky, clyde};

		for (Ghost ghost : ghosts){
	
			ghost.updateStatus(environment, player1.getPos()[0], player1.getPos()[1], player2.getPos()[0], player2.getPos()[1]);

			if (!ghost.isActive()){
				continue;
			}
			
			//find the opposite of the ghost's current direction
			String opposite = "";
			if (ghost.getDirection().equalsIgnoreCase("up")){
				opposite = "down";
			}
			else if (ghost.getDirection().equalsIgnoreCase("down")){
				opposite = "up";
			}
			else if (ghost.getDirection().equalsIgnoreCase("left")){
				opposite = "right";
			}
			else if (ghost.getDirection().equalsIgnoreCase("right")){
				opposite = "left";
			}

			//only choose a new direction when lined up with a tile
			if (ghost.getX() % 50 == 0 && ghost.getY() % 50 == 0){
				ghost.pathfind(player1Pos, player2Pos, player1.getDirection(), player2.getDirection());

				String horizontal = ghost.getCloserPlayerHorizontalDirection();
				String vertical = ghost.getCloserPlayerVerticalDirection();

				//try moving horizontally toward the closer player
				if (!horizontal.equals("same") && allowGhostMovement(ghost, horizontal) && !horizontal.equals(opposite)){
					ghost.setDirection(horizontal);
				}
				//otherwise try moving vertically toward the closer player
				else if (!vertical.equals("same") && allowGhostMovement(ghost, vertical) && !vertical.equals(opposite)){
					ghost.setDirection(vertical);
				}
				//if neither direction works, find another random open direction
				else {
					int random = (int) (Math.random() * 4);
					boolean foundDirection = false;

					for (int i = 0; i < 4; i++) {
						String randomDirection = "";

						if (random == 0) randomDirection = "up";
						else if (random == 1) randomDirection = "down";
						else if (random == 2) randomDirection = "left";
						else if (random == 3) randomDirection = "right";

						if (!randomDirection.equals(opposite) && allowGhostMovement(ghost, randomDirection)){
							ghost.setDirection(randomDirection);
							foundDirection = true;
							break;
						}

						random++;
						if (random == 4) random = 0;
					}

					//if no other direction is available, allow the ghost to turn around
					if (!foundDirection && allowGhostMovement(ghost, opposite)){
						ghost.setDirection(opposite);
					}
				}
        	}
			//move the ghost
			if (allowGhostMovement(ghost, ghost.getDirection())){
				ghost.moveGhost();
			}
    	}
	}

	private boolean allowGhostMovement(Ghost ghost, String direction){
		//convert coordinates into grid
		int ghostGridX = ghost.getX() / 50 + 1;
		int ghostGridY = ghost.getY() / 50 + 1;
		//check the tile in the direction the ghost wants to move
		if (direction.equals("left")){
			//if the ghost is between tiles it can keep moving
			if (ghost.getX() % 50 != 0) return true;
			ghostGridX--;
		}
		else if (direction.equals("right")){
			//if the ghost is between tiles it can keep moving
			if (ghost.getX() % 50 != 0) return true;
			ghostGridX++;
		}
		else if (direction.equals("up")){
			//if the ghost is between tiles it can keep moving
			if (ghost.getY() % 50 != 0) return true;
			ghostGridY--;
		}
		else if (direction.equals("down")){
			//if the ghost is between tiles it can keep moving
			if (ghost.getY() % 50 != 0) return true;
			ghostGridY++;
		}
		//make sure it stays in the map
		if (ghostGridX < 1 || ghostGridY < 1 || ghostGridX > 16 || ghostGridY > 16){
			return false;
		}
		//check whether its a wall
		return !environment[((ghostGridY - 1) * 16) + (ghostGridX - 1)].getFilledTile();
	}

	//9 key
	public void debugKey(){
		if (gameRunning){
			//end the current round
			gameRunning = false;
			player1.stopSounds();
			player2.stopSounds();
			//add 3 points to each player
			player1.addScore(3);
			player2.addScore(3);
			if (player1.getScore() >= 25 || player2.getScore() >= 25){
				menu.gameOver();
				round = 0;
			}
			else{
				menu.endScreen(3);
			}
		}
		else{
			//hide buttons and start the next round
			menu.debugMenu();
			if (player1.getScore() >= 25 || player2.getScore() >= 25){
				player1.resetStats();
				player2.resetStats();
				round = 0;
			}
			startRound();
		}
	}
}