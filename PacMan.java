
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
			drawPlayers(g, g2d);
			/*
			for (Environment each : environment) {
				each.drawEnvironment(g);
			}
			*/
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
		Environment[] environment = new Environment[256];
		if (round == 1) {
			//row 1
			environment[0] = new Environment(1, 1, true);
			environment[1] = new Environment(2, 1, true);
			environment[2] = new Environment(3, 1, true);
			environment[3] = new Environment(4, 1, true);
			environment[4] = new Environment(5, 1, true);
			environment[5] = new Environment(6, 1, false);
			environment[6] = new Environment(7, 1, true);
			environment[7] = new Environment(8, 1, true);
			environment[8] = new Environment(9, 1, true);
			environment[9] = new Environment(10, 1, true);
			environment[10] = new Environment(11, 1, false);
			environment[11] = new Environment(12, 1, true);
			environment[12] = new Environment(13, 1, true);
			environment[13] = new Environment(14, 1, true);
			environment[14] = new Environment(15, 1, true);
			environment[15] = new Environment(16, 1, true);
			//row 2
			environment[16] = new Environment(1, 2, true);
			environment[17] = new Environment(2, 2, true);
			environment[18] = new Environment(3, 2, true);
			environment[19] = new Environment(4, 2, true);
			environment[20] = new Environment(5, 2, true);
			environment[21] = new Environment(6, 2, false);
			environment[22] = new Environment(7, 2, true);
			environment[23] = new Environment(8, 2, true);
			environment[24] = new Environment(9, 2, true);
			environment[25] = new Environment(10, 2, true);
			environment[26] = new Environment(11, 2, false);
			environment[27] = new Environment(12, 2, true);
			environment[28] = new Environment(13, 2, true);
			environment[29] = new Environment(14, 2, true);
			environment[30] = new Environment(15, 2, true);
			environment[31] = new Environment(16, 2, true);
			//row 3
			environment[32] = new Environment(1, 3, true);
			environment[33] = new Environment(2, 3, true);
			environment[34] = new Environment(3, 3, true);
			environment[35] = new Environment(4, 3, true);
			environment[36] = new Environment(5, 3, true);
			environment[37] = new Environment(6, 3, false);
			environment[38] = new Environment(7, 3, true);
			environment[39] = new Environment(8, 3, true);
			environment[40] = new Environment(9, 3, true);
			environment[41] = new Environment(10, 3, true);
			environment[42] = new Environment(11, 3, false);
			environment[43] = new Environment(12, 3, true);
			environment[44] = new Environment(13, 3, true);
			environment[45] = new Environment(14, 3, true);
			environment[46] = new Environment(15, 3, true);
			environment[47] = new Environment(16, 3, true);
			//row 4
			environment[48] = new Environment(1, 4, true);
			environment[49] = new Environment(2, 4, true);
			environment[50] = new Environment(3, 4, true);
			environment[51] = new Environment(4, 4, true);
			environment[52] = new Environment(5, 4, true);
			environment[53] = new Environment(6, 4, false);
			environment[54] = new Environment(7, 4, false);
			environment[55] = new Environment(8, 4, false);
			environment[56] = new Environment(9, 4, false);
			environment[57] = new Environment(10, 4, false);
			environment[58] = new Environment(11, 4, false);
			environment[59] = new Environment(12, 4, true);
			environment[60] = new Environment(13, 4, true);
			environment[61] = new Environment(14, 4, true);
			environment[62] = new Environment(15, 4, true);
			environment[63] = new Environment(16, 4, true);
			//row 5
			environment[64] = new Environment(1, 5, false);
			environment[65] = new Environment(2, 5, false);
			environment[66] = new Environment(3, 5, false);
			environment[67] = new Environment(4, 5, false);
			environment[68] = new Environment(5, 5, false);
			environment[69] = new Environment(6, 5, false);
			environment[70] = new Environment(7, 5, true);
			environment[71] = new Environment(8, 5, false);
			environment[72] = new Environment(9, 5, true);
			environment[73] = new Environment(10, 5, true);
			environment[74] = new Environment(11, 5, false);
			environment[75] = new Environment(12, 5, false);
			environment[76] = new Environment(13, 5, false);
			environment[77] = new Environment(14, 5, false);
			environment[78] = new Environment(15, 5, false);
			environment[79] = new Environment(16, 5, false);
			//row 6
			environment[80] = new Environment(1, 6, false);
			environment[81] = new Environment(2, 6, true);
			environment[82] = new Environment(3, 6, true);
			environment[83] = new Environment(4, 6, true);
			environment[84] = new Environment(5, 6, true);
			environment[85] = new Environment(6, 6, false);
			environment[86] = new Environment(7, 6, true);
			environment[87] = new Environment(8, 6, false);
			environment[88] = new Environment(9, 6, true);
			environment[89] = new Environment(10, 6, true);
			environment[90] = new Environment(11, 6, false);
			environment[91] = new Environment(12, 6, true);
			environment[92] = new Environment(13, 6, true);
			environment[93] = new Environment(14, 6, true);
			environment[94] = new Environment(15, 6, true);
			environment[95] = new Environment(16, 6, false);
			//row 7
			environment[96] = new Environment(1, 7, false);
			environment[97] = new Environment(2, 7, false);
			environment[98] = new Environment(3, 7, false);
			environment[99] = new Environment(4, 7, false);
			environment[100] = new Environment(5, 7, false);
			environment[101] = new Environment(6, 7, false);
			environment[102] = new Environment(7, 7, false);
			environment[103] = new Environment(8, 7, false);
			environment[104] = new Environment(9, 7, false);
			environment[105] = new Environment(10, 7, false);
			environment[106] = new Environment(11, 7, false);
			environment[107] = new Environment(12, 7, false);
			environment[108] = new Environment(13, 7, false);
			environment[109] = new Environment(14, 7, false);
			environment[110] = new Environment(15, 7, false);
			environment[111] = new Environment(16, 7, false);
			//row 8
			environment[112] = new Environment(1, 8, true);
			environment[113] = new Environment(2, 8, false);
			environment[114] = new Environment(3, 8, true);
			environment[115] = new Environment(4, 8, true);
			environment[116] = new Environment(5, 8, true);
			environment[117] = new Environment(6, 8, false);
			environment[118] = new Environment(7, 8, false);
			environment[119] = new Environment(8, 8, false);
			environment[120] = new Environment(9, 8, false);
			environment[121] = new Environment(10, 8, false);
			environment[122] = new Environment(11, 8, false);
			environment[123] = new Environment(12, 8, false);
			environment[124] = new Environment(13, 8, false);
			environment[125] = new Environment(14, 8, false);
			environment[126] = new Environment(15, 8, false);
			environment[127] = new Environment(16, 8, false);
		}
	}
	// public boolean allowMovement(Player player, String direction){}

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