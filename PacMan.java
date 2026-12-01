
//graphics
import javax.swing.*;
import java.awt.*;

public class PacMan {
	// instance variables
	/*
	 * private Ghost[] ghosts;
	 * private Pellet[] pellets;
	 * private Environment[] environment;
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
	}

	public void animate() {
		player1.idleAnimation();
		player2.idleAnimation();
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

	public void drawMenu(Graphics g, Graphics2D g2d) {
		menu.drawMenu(g, g2d);
	}

	public void drawGameBackground(Graphics g, Graphics2D g2d){
		//background
		g.setColor(new Color(8, 8, 30));
        g.fillRect(0, 0, 800, 800);
        //dots
        for (int x = 25; x<=775; x+= 40){
            for (int y = 25; y<=775; y+=40){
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

	// public boolean allowMovement(Player player, String direction){}
	
}