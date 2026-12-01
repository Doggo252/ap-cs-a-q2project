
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
			environment[118] = new Environment(7, 8, true);
			environment[119] = new Environment(8, 8, true);
			environment[120] = new Environment(9, 8, true);
			environment[121] = new Environment(10, 8, true);
			environment[122] = new Environment(11, 8, false);
			environment[123] = new Environment(12, 8, true);
			environment[124] = new Environment(13, 8, true);
			environment[125] = new Environment(14, 8, true);
			environment[126] = new Environment(15, 8, false);
			environment[127] = new Environment(16, 8, true);
			//row 9
			environment[128] = new Environment(1, 9, true);
			environment[129] = new Environment(2, 9, false);
			environment[130] = new Environment(3, 9, true);
			environment[131] = new Environment(4, 9, true);
			environment[132] = new Environment(5, 9, true);
			environment[133] = new Environment(6, 9, false);
			environment[134] = new Environment(7, 9, true);
			environment[135] = new Environment(8, 9, true);
			environment[136] = new Environment(9, 9, true);
			environment[137] = new Environment(10,9, true);
			environment[138] = new Environment(11, 9, false);
			environment[139] = new Environment(12, 9, true);
			environment[140] = new Environment(13, 9, true);
			environment[141] = new Environment(14, 9, true);
			environment[142] = new Environment(15, 9, false);
			environment[143] = new Environment(16, 9, true);
			//row 10
			environment[144] = new Environment(1, 10, false);
			environment[145] = new Environment(2, 10, false);
			environment[146] = new Environment(3, 10, false);
			environment[147] = new Environment(4, 10, false);
			environment[148] = new Environment(5, 10, false);
			environment[149] = new Environment(6, 10, false);
			environment[150] = new Environment(7, 10, false);
			environment[151] = new Environment(8, 10, false);
			environment[152] = new Environment(9, 10, false);
			environment[153] = new Environment(10, 10, false);
			environment[154] = new Environment(11, 10, false);
			environment[155] = new Environment(12, 10, false);
			environment[156] = new Environment(13, 10, false);
			environment[157] = new Environment(14, 10, false);
			environment[158] = new Environment(15, 10, false);
			environment[159] = new Environment(16, 10, false);
			//row 11
			environment[160] = new Environment(1, 11, false);
			environment[161] = new Environment(2, 11, true);
			environment[162] = new Environment(3, 11, true);
			environment[163] = new Environment(4, 11, true);
			environment[164] = new Environment(5, 11, true);
			environment[165] = new Environment(6, 11, false);
			environment[166] = new Environment(7, 11, true);
			environment[167] = new Environment(8, 11, true);
			environment[168] = new Environment(9, 11, false);
			environment[169] = new Environment(10, 11, true);
			environment[170] = new Environment(11, 11, false);
			environment[171] = new Environment(12, 11, true);
			environment[172] = new Environment(13, 11, true);
			environment[173] = new Environment(14, 11, true);
			environment[174] = new Environment(15, 11, true);
			environment[175] = new Environment(16, 11, false);
			//row 12
			environment[176] = new Environment(1, 12, false);
			environment[177] = new Environment(2, 12, false);
			environment[178] = new Environment(3, 12, false);
			environment[179] = new Environment(4, 12, false);
			environment[180] = new Environment(5, 12, false);
			environment[181] = new Environment(6, 12, false);
			environment[182] = new Environment(7, 12, true);
			environment[183] = new Environment(8, 12, true);
			environment[184] = new Environment(9, 12, false);
			environment[185] = new Environment(10, 12, true);
			environment[186] = new Environment(11, 12, false);
			environment[187] = new Environment(12, 12, false);
			environment[188] = new Environment(13, 12, false);
			environment[189] = new Environment(14, 12, false);
			environment[190] = new Environment(15, 12, false);
			environment[191] = new Environment(16, 12, false);
			//row 13
			environment[192] = new Environment(1, 13, true);
			environment[193] = new Environment(2, 13, true);
			environment[194] = new Environment(3, 13, true);
			environment[195] = new Environment(4, 13, true);
			environment[196] = new Environment(5, 13, true);
			environment[197] = new Environment(6, 13, false);
			environment[198] = new Environment(7, 13, false);
			environment[199] = new Environment(8, 13, false);
			environment[200] = new Environment(9, 13, false);
			environment[201] = new Environment(10, 13, false);
			environment[202] = new Environment(11, 13, false);
			environment[203] = new Environment(12, 13, true);
			environment[204] = new Environment(13, 13, true);
			environment[205] = new Environment(14, 13, true);
			environment[206] = new Environment(15, 13, true);
			environment[207] = new Environment(16, 13, true);
			//row 14
			environment[208] = new Environment(1, 14, true);
			environment[209] = new Environment(2, 14, true);
			environment[210] = new Environment(3, 14, true);
			environment[211] = new Environment(4, 14, true);
			environment[212] = new Environment(5, 14, true);
			environment[213] = new Environment(6, 14, false);
			environment[214] = new Environment(7, 14, true);
			environment[215] = new Environment(8, 14, true);
			environment[216] = new Environment(9, 14, true);
			environment[217] = new Environment(10, 14, true);
			environment[218] = new Environment(11, 14, false);
			environment[219] = new Environment(12, 14, true);
			environment[220] = new Environment(13, 14, true);
			environment[221] = new Environment(14, 14, true);
			environment[222] = new Environment(15, 14, true);
			environment[223] = new Environment(16, 14, true);
			//row 15
			environment[224] = new Environment(1, 15, true);
			environment[225] = new Environment(2, 15, true);
			environment[226] = new Environment(3, 15, true);
			environment[227] = new Environment(4, 15, true);
			environment[228] = new Environment(5, 15, true);
			environment[229] = new Environment(6, 15, false);
			environment[230] = new Environment(7, 15, true);
			environment[231] = new Environment(8, 15, true);
			environment[232] = new Environment(9, 15, true);
			environment[233] = new Environment(10, 15, true);
			environment[234] = new Environment(11, 15, false);
			environment[235] = new Environment(12, 15, true);
			environment[236] = new Environment(13, 15, true);
			environment[237] = new Environment(14, 15, true);
			environment[238] = new Environment(15, 15, true);
			environment[239] = new Environment(16, 15, true);
			//row 16
			environment[240] = new Environment(1, 16, true);
			environment[241] = new Environment(2, 16, true);
			environment[242] = new Environment(3, 16, true);
			environment[243] = new Environment(4, 16, true);
			environment[244] = new Environment(5, 16, true);
			environment[245] = new Environment(6, 16, false);
			environment[246] = new Environment(7, 16, true);
			environment[247] = new Environment(8, 16, true);
			environment[248] = new Environment(9, 16, true);
			environment[249] = new Environment(10, 16, true);
			environment[250] = new Environment(11, 16, false);
			environment[251] = new Environment(12, 16, true);
			environment[252] = new Environment(13, 16, true);
			environment[253] = new Environment(14, 16, true);
			environment[254] = new Environment(15, 16, true);
			environment[255] = new Environment(16, 16, true);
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