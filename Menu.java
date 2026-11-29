//imports
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.concurrent.ExecutionException;
import java.io.File;

public class Menu implements ActionListener {
    // instance variables
    private boolean state;
    private String menu;
    private JButton playButton, helpButton, settingsButton;
    private Color black, white, background, foreground, yellow;
    private Runnable startGame;
    private Font pacManFont1, pacManFont, pacManBig, pacManMed, pacManSmall;
    private Screen screen;

    public Menu(Screen screen, Runnable startGame) {
        black = new Color(0, 0, 0);
        white = new Color(255, 255, 255);
        background = new Color(8, 8, 30);
        foreground = new Color(255, 214, 0);
        yellow = new Color(255, 214, 0);
        this.startGame = startGame;
        this.screen = screen;
        menu = "default";

        //button font
        try {
            pacManFont1 = Font.createFont(Font.TRUETYPE_FONT, new File("PacManFont.ttf"));
        }
        catch(Exception e){
            pacManFont1 = new Font("Monospaced", Font.BOLD, 18);
        }
        
        pacManFont = pacManFont1.deriveFont(16f);
        pacManBig = pacManFont1.deriveFont(80f);
        pacManMed = pacManFont1.deriveFont(24f);
        pacManSmall = pacManFont1.deriveFont(12f);

        //play button
        playButton = new JButton("Play");
        playButton.setBounds(300, 410, 200, 60); //x, y, width, height
        screen.add(playButton);
        playButton.addActionListener(this);
        //make it look fancy
        playButton.setContentAreaFilled(false);
        playButton.setOpaque(true);
        playButton.setBackground(background); //colors
        playButton.setForeground(foreground);
        playButton.setBorder(BorderFactory.createLineBorder(yellow, 3)); //create a border object with color yellow, thickness 3
        playButton.setFont(pacManFont); //set the font to pacman
        playButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)); //change the cursor to a grab cursor when hovering over the button
        //help button
        helpButton = new JButton("Help");
        helpButton.setBounds(300, 510, 200, 60); //x, y, width, height
        screen.add(helpButton);
        helpButton.addActionListener(this);
        //make it look fancy
        helpButton.setContentAreaFilled(false);
        helpButton.setOpaque(true);
        helpButton.setBackground(background); //colors
        helpButton.setForeground(foreground);
        helpButton.setBorder(BorderFactory.createLineBorder(yellow, 3)); //create a border object with color yellow, thickness 3
        helpButton.setFont(pacManFont); //set the font to pacman
        helpButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)); //change the cursor to a grab cursor when hovering over the button
        //settings button
        settingsButton = new JButton("Settings");
        settingsButton.setBounds(300, 610, 200, 60); //x, y, width, height
        screen.add(settingsButton);
        settingsButton.addActionListener(this);
        //make it look fancy
        settingsButton.setContentAreaFilled(false);
        settingsButton.setOpaque(true);
        settingsButton.setBackground(background); //colors
        settingsButton.setForeground(foreground);
        settingsButton.setBorder(BorderFactory.createLineBorder(yellow, 3)); //create a border object with color yellow, thickness 3
        settingsButton.setFont(pacManFont); //set the font to pacman
        settingsButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)); //change the cursor to a grab cursor when hovering over the button
    }

    public void animate() {
    }

    public void updateMenu() {
    }

    public void drawMenu(Graphics g, Graphics2D g2d) {
        //background
        drawRect(g, 0, 0, 800, 800, background);
        //dots
        for (int x = 25; x<=775; x+= 40){
            for (int y = 25; y<=775; y+=40){
                drawOval(g, x, y, 5, 5, new Color(32, 32, 78));
            }
        }
        //borders
        outlineRoundRect(g2d, 5, 20, 10, 10, 780, 780, new Color(50, 80, 255));
        outlineRoundRect(g2d, 3, 20, 25, 25, 750, 750, new Color(50, 80, 255));
        if (menu.equals("default")){
            //title
            writeText(g2d, 130, 250, "PAC-MAN", pacManBig, new Color(25, 35, 130));
            writeText(g2d, 125, 245, "PAC-MAN", pacManBig, new Color(255, 70, 150));
            writeText(g2d, 120, 240, "PAC-MAN", pacManBig, new Color(255, 214, 0));
            writeText(g2d, 247, 305, "BATTLE ROYALE", pacManMed, new Color(255, 70, 150));
            writeText(g2d, 244, 302, "BATTLE ROYALE", pacManMed, white);
            drawRect(g, 110, 288, 120, 4, yellow);
            drawRect(g, 570, 288, 120, 4, yellow);
            //make sure buttons are on if turned off earlier
            playButton.setVisible(true);
            helpButton.setVisible(true);
            settingsButton.setVisible(true);
        }
        else if (menu.equals("help")){
            //panel
            drawRect(g, 200, 200, 400, 400, new Color(50, 80, 255));
            //turn off buttons
            playButton.setVisible(false);
            helpButton.setVisible(false);
            settingsButton.setVisible(false);
            writeText(g2d, 220, 244, "HELP MENU", pacManMed, white);
            writeText(g2d, 220, 268, "Pac-Man Battle Royale is a ", pacManSmall, white);
            writeText(g2d, 220, 284, "multiplayer (vs.) game between", pacManSmall, white);
            writeText(g2d, 218, 300, "two players.", pacManSmall, white);
            writeText(g2d, 220, 316, "", pacManSmall, white);
            writeText(g2d, 220, 332, "Point Structure:", pacManSmall, white);
            writeText(g2d, 230, 348, "Survive till the end of the", pacManSmall, white);
            writeText(g2d, 229, 364, "round: +3 points", pacManSmall, white);
            writeText(g2d, 230, 380, "Eat your opponent: +1 bonus", pacManSmall, white);
            writeText(g2d, 230, 396, "point, 4 total for winning", pacManSmall, white);
            writeText(g2d, 230, 412, "Eat a ghost: +1 point", pacManSmall, white);
            writeText(g2d, 230, 428, "Eat a fruit: +1 point", pacManSmall, white);
            writeText(g2d, 227, 444, "The first player to reach 25", pacManSmall, white);
            writeText(g2d, 230, 460, "points wins!", pacManSmall, white);
            writeText(g2d, 220, 476, "", pacManSmall, white);
            writeText(g2d, 220, 492, "", pacManSmall, white);
            writeText(g2d, 220, 508, "", pacManSmall, white);
            writeText(g2d, 220, 524, "", pacManSmall, white);
            writeText(g2d, 220, 540, "", pacManSmall, white);
            writeText(g2d, 220, 556, "", pacManSmall, white);
            
            /*Round Win (Surviving): +3 points
Winning by Eating Your Opponent: +1 bonus point (4 points total for a direct chomp win)
Ghost Chomp: +1 point per ghost eaten while powered up
Fruit Grab: +1 point (rewards controlling the center maze)
First to 25 points wins
 */
            writeText(g2d, 220, 580, "Press esc to exit", pacManFont, yellow);
        }
        else if (menu.equals("settings")){
            //panel
            drawRect(g, 200, 200, 400, 400, new Color(50, 80, 255));
            //turn off buttons
            playButton.setVisible(false);
            helpButton.setVisible(false);
            settingsButton.setVisible(false);
            writeText(g2d, 220, 244, "SETTINGS MENU", pacManMed, white);
            writeText(g2d, 220, 268, "Pac-Man Battle Royale is a ", pacManSmall, white);
            writeText(g2d, 220, 284, "multiplayer (vs.) game between", pacManSmall, white);
            writeText(g2d, 218, 300, "two players.", pacManSmall, white);
            writeText(g2d, 220, 316, "", pacManSmall, white);
            writeText(g2d, 220, 332, "Controls:", pacManSmall, white);
            writeText(g2d, 230, 348, "WASD (Player 1)", pacManSmall, white);
            writeText(g2d, 229, 364, "Arrow Keys (Player 2)", pacManSmall, white);
            writeText(g2d, 230, 380, "", pacManSmall, white);
            writeText(g2d, 230, 396, "", pacManSmall, white);
            writeText(g2d, 230, 412, "", pacManSmall, white);
            writeText(g2d, 230, 428, "", pacManSmall, white);
            writeText(g2d, 227, 444, "", pacManSmall, white);
            writeText(g2d, 230, 460, "", pacManSmall, white);
            writeText(g2d, 220, 476, "", pacManSmall, white);
            writeText(g2d, 220, 492, "", pacManSmall, white);
            writeText(g2d, 220, 508, "", pacManSmall, white);
            writeText(g2d, 220, 524, "", pacManSmall, white);
            writeText(g2d, 220, 540, "", pacManSmall, white);
            writeText(g2d, 220, 556, "", pacManSmall, white);
        }
        else{
            System.out.println("ERROR OCCURRED.");
        }
    }

    public void actionPerformed(ActionEvent e) {
        // Check to see if the button was pushed
        if (e.getSource() == playButton) {
            System.out.println("Play Button Pressed");
            startGame.run();
        }
        if (e.getSource() == helpButton) {
            System.out.println("Help Button Pressed");
            menu = "help";
            screen.repaint();
        }
        if (e.getSource() == settingsButton) {
            System.out.println("Settings Button Pressed");
            menu = "settings";
            screen.repaint();
        }
    }

    public void closeMenus(){
        menu = "default";
        screen.repaint();
    }



    //GRAPHICS HELPERS
    // draw an oval given coordinates, dimensions, and color
	private void drawOval(Graphics g, int x, int y, int width, int height, Color color) {
		g.setColor(color); // set color
		g.fillOval(x, y, width, height); // draw the oval
	}
	// draw a rect given coordinates, dimensions, and color
	private void drawRect(Graphics g, int x, int y, int length, int width, Color color) {
		g.setColor(color); // set color
		g.fillRect(x, y, length, width); // draw the rect
	}
	// uses graphics2D to draw a line - since Graphics doesn't have this. It takes
	// the width of the line, end points, and color
	private void drawLine(Graphics2D g2d, int width, int x1, int y1, int x2, int y2, Color color) {
		g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON); // smooth diagonal lines
		g2d.setStroke(new BasicStroke(width, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER)); // thickness set to width, rect like edges, chained lines
		g2d.setColor(color); // set color
		g2d.drawLine(x1, y1, x2, y2); // draw the line
	}
	// writes text (using graphics2d), given location, text, font/size, and color
	private void writeText(Graphics2D g2d, int x, int y, String text, Font font, Color color) {
		g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON); // smooth text
		g2d.setFont(font);
		g2d.setColor(color);
		g2d.drawString(text, x, y);
	}
    // draw a quadrilateral given 4 points and color
	private void drawQuad(Graphics g, int x1, int y1, int x2, int y2, int x3, int y3, int x4, int y4, Color color) {
		int[] xArray = new int[4];
		int[] yArray = new int[4];
		xArray[0] = x1;
		xArray[1] = x2;
		xArray[2] = x3;
		xArray[3] = x4;
		yArray[0] = y1;
		yArray[1] = y2;
		yArray[2] = y3;
		yArray[3] = y4;
		g.setColor(color);
		g.fillPolygon(xArray, yArray, 4);
	}
	// quad outline
	private void outlineRoundRect(Graphics2D g2d, int thickness, int roundness, int x, int y, int width, int height, Color color) {
		g2d.setColor(color);
		g2d.setStroke(new BasicStroke(thickness));
		g2d.drawRoundRect(x, y, width, height, roundness, roundness);
	}
}