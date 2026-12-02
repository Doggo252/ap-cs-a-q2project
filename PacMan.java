
//graphics
import javax.swing.*;
import java.awt.*;

public class PacMan {
	// instance variables
	private Environment[] environment;
	/*
	 * private Ghost[] ghosts;
	 * private Pellet[] pellets;
	 * private PowerUp[] powerUps;
	 */
	private Menu menu;
	private Player player1, player2;
	private int round;
	private boolean gameRunning;

	// constructor
	public PacMan(Screen screen) {
		menu = new Menu(screen, this::startGame);
		player1 = new Player(100, 100);
		player2 = new Player(500, 500);
		gameRunning = false;
		round = 1;
		environment = new Environment[256];
		createEnvironment();
	}

	public void animate() {
		player1.idleAnimation();
		player2.idleAnimation();
		player1.movePlayer();
		player2.movePlayer();
	}

	public void drawScore(boolean gameRunning) {
	}
	/*
	 * public void checkCollisionGhost(Ghost[] ghosts){}
	 * public void checkCollisionPellet(Pellet[] pellets){}
	 * public void checkCollisionPowerUp(PowerUp[] powerUps){}
	 * public void checkCollisionPlayer(Player player){}
	 */

	public void drawPellets() {
	}

	public void updateScore() {
	}

	public void startGame() {
		System.out.println("Game Logic Started!");
		gameRunning = true;
	}

	public void drawPlayers(Graphics g, Graphics2D g2d) {
		player1.drawPlayer(g, g2d);
		player2.drawPlayer(g, g2d);
	}

	public void drawGame(Graphics g, Graphics2D g2d) {
		if (gameRunning) {
			drawGameBackground(g, g2d);
			for (Environment each : environment) {
				each.drawEnvironment(g);
			}
			drawPlayers(g, g2d);
		} else {
			menu.drawMenu(g, g2d);
		}
	}

	public void drawGameBackground(Graphics g, Graphics2D g2d) {
		// background
		g.setColor(new Color(8, 8, 30));
		g.fillRect(0, 0, 800, 800);
		// dots
		for (int x = 25; x <= 775; x += 40) {
			for (int y = 25; y <= 775; y += 40) {
				g.setColor(new Color(32, 32, 78));
				g.fillOval(x, y, 5, 5);
			}
		}
	}

	public void closeMenus() {
		menu.closeMenus();
	}

	public boolean isGameRunning() {
		return gameRunning;
	}

	public void createEnvironment() {
		//a variable so i can easiky see which tiles are filled on the map
		int x = 1;
		int[] map = new int[256];
		int column = 1;
		int row = 1;
		boolean tileFilled;

		if (round == 1){
			//create a map to loop through
			map = new int[]{
				x,x,x,x,x,0,x,x,x,x,0,x,x,x,x,x,    
				x,x,x,x,x,0,x,x,x,x,0,x,x,x,x,x,    
				x,x,x,x,x,0,x,x,x,x,0,x,x,x,x,x,    
				x,x,x,x,x,0,0,0,0,0,0,x,x,x,x,x,    
				0,0,0,0,0,0,x,0,x,x,0,0,0,0,0,0,    
				0,x,x,x,x,0,x,0,x,x,0,x,x,x,x,0,    
				0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,
				x,0,x,x,x,0,x,x,x,x,0,x,x,x,0,x,
				x,0,x,x,x,0,x,x,x,x,0,x,x,x,0,x,
				0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,
				0,x,x,x,x,0,x,x,0,x,0,x,x,x,x,0,
				0,0,0,0,0,0,x,x,0,x,0,0,0,0,0,0,    
				x,x,x,x,x,0,0,0,0,0,0,x,x,x,x,x,  
				x,x,x,x,x,0,x,x,x,x,0,x,x,x,x,x, 
				x,x,x,x,x,0,x,x,x,x,0,x,x,x,x,x, 
				x,x,x,x,x,0,x,x,x,x,0,x,x,x,x,x, 
			};
		}
		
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
	public boolean allowMovement(int player, String direction){
		int x, y;
		if (player == 1){
			x = player1.getPos()[0];
			y = player1.getPos()[1];
		}
		else{
			x = player2.getPos()[0];
			y = player2.getPos()[1];
		}
		int playerGridX = (int) (x/50);
		int playerGridY = (int) (y/50);

		//find the grid space that is in the direction selected
		if (direction.equalsIgnoreCase("up")){
			return environment[((playerGridY-2)*16) + (playerGridX-1)].getFilledTile();
		}
		else if (direction.equalsIgnoreCase("down")){
			return environment[((playerGridY)*16) + (playerGridX-1)].getFilledTile();
		}
		else if (direction.equalsIgnoreCase("left")){
			return environment[((playerGridY-1)*16) + (playerGridX-2)].getFilledTile();
		}
		else if (direction.equalsIgnoreCase("right")){
			return environment[((playerGridY-1)*16) + (playerGridX)].getFilledTile();
		}
		//print to see if its breaking
		System.out.println("THE ALLOW MOVEMENT METHOD IS BROKEN");
		return false;
	}

	public void movePlayer(String direction, int player){
		if (player == 1){
			if (direction.equals("up")){
				player1.moveUp();
			}
			if (direction.equals("down")){
				player1.moveDown();
			}
			if (direction.equals("left")){
				player1.moveLeft();
			}
			if (direction.equals("right")){
				player1.moveRight();
			}
		}
		else if (player == 2){
			if (direction.equals("up")){
				player2.moveUp();
			}
			if (direction.equals("down")){
				player2.moveDown();
			}
			if (direction.equals("left")){
				player2.moveLeft();
			}
			if (direction.equals("right")){
				player2.moveRight();
			}
		}
	}
}