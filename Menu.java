//imports
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.concurrent.ExecutionException;
import java.io.*;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

public class Menu implements ActionListener {
    // instance variables
    private String menu, stashedMenu, playerThatDied;
    private JButton playButton, helpButton, settingsButton;
    private Color white, background, foreground, yellow, cyan;
    private Runnable startRound;
    private Font pacManFontDefault, pacManFont, pacManBig, pacManMed, pacManSmall, pacManMediumBigger;
    private Screen screen;
    private BufferedImage statsTable;
    private Player player1, player2;
    private Clip gameStartSound, intermissionSound;
    private boolean firstTime;

    public Menu(Screen screen, Runnable startRound, Player player1, Player player2) {
        white = new Color(255, 255, 255);
        background = new Color(8, 8, 30);
        foreground = new Color(255, 214, 0);
        yellow = new Color(255, 214, 0);
        cyan = new Color(5, 232, 252);
        this.startRound = startRound;
        this.screen = screen;
        this.player1 = player1;
        this.player2 = player2;
        menu = "default";
        stashedMenu = "default";

        //font
        try {
            pacManFontDefault = Font.createFont(Font.TRUETYPE_FONT, new File("PacManFont.ttf"));
        }
        catch(Exception e){
            pacManFontDefault = new Font("Monospaced", Font.BOLD, 18);
        }

        //images
        try {
            statsTable = ImageIO.read(new File("images/statsTable.png"));
        }
        catch(Exception e){
            e.printStackTrace();
            statsTable = null;
        }
        
        pacManFont = pacManFontDefault.deriveFont(16f);
        pacManBig = pacManFontDefault.deriveFont(80f);
        pacManMed = pacManFontDefault.deriveFont(24f);
        pacManSmall = pacManFontDefault.deriveFont(12f);
        pacManMediumBigger = pacManFontDefault.deriveFont(50f);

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

        //gamestart
        try {
            gameStartSound = AudioSystem.getClip();
            gameStartSound.open(AudioSystem.getAudioInputStream(new File("sounds/gameStart.wav").getAbsoluteFile()));
            intermissionSound = AudioSystem.getClip();
            intermissionSound.open(AudioSystem.getAudioInputStream(new File("sounds/intermission.wav").getAbsoluteFile()));
        } catch (Exception exc) {
            System.out.println("You do not have any connected output/audio device!\nPlease connect an audio device to your system before starting the game.");
            System.exit(0);
        }

        firstTime = true;
    }

    //draw menu based on state
    public void drawMenu(Graphics g, Graphics2D g2d) {
        //background
        drawRect(g, 0, 0, 800, 800, background);
        //dots
        for (int x = 37; x<=775; x+= 40){
            for (int y = 37; y<=775; y+=40){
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
            //make sure buttons are on and in the right position if turned off earlier
            playButton.setLocation(300, 410);
            helpButton.setLocation(300, 510);
            settingsButton.setLocation(300, 610);
            playButton.setVisible(true);
            helpButton.setVisible(true);
            settingsButton.setVisible(true);
            if (firstTime){
                gameStartSound.start();
                firstTime = false;
            }
        }
        else if (menu.equals("help")){
            //panel
            drawRect(g, 200, 200, 400, 400, new Color(50, 80, 255));
            //turn off buttons
            playButton.setVisible(false);
            helpButton.setVisible(false);
            settingsButton.setVisible(false);
            writeText(g2d, 294, 244, "HELP MENU", pacManMed, white);
            writeText(g2d, 220, 268, "Pac-Man Battle Royale is a ", pacManSmall, white);
            writeText(g2d, 220, 284, "multiplayer (vs.) game between", pacManSmall, white);
            writeText(g2d, 220, 300, "two players.", pacManSmall, white);
            writeText(g2d, 220, 316, "", pacManSmall, white);
            writeText(g2d, 220, 332, "Point Structure:", pacManSmall, white);
            writeText(g2d, 230, 348, "Survive till the end of the", pacManSmall, white);
            writeText(g2d, 230, 364, "round: +3 points", pacManSmall, white);
            writeText(g2d, 230, 380, "Eat your opponent: +1 bonus", pacManSmall, white);
            writeText(g2d, 230, 396, "point, 4 total for winning", pacManSmall, white);
            writeText(g2d, 230, 412, "Eat a ghost: +1 point", pacManSmall, white);
            writeText(g2d, 230, 428, "Eat a fruit: +1 point", pacManSmall, white);
            writeText(g2d, 228, 444, "The first player to reach 25", pacManSmall, white);
            writeText(g2d, 230, 460, "points wins!", pacManSmall, white);
            writeText(g2d, 220, 476, "", pacManSmall, white);
            writeText(g2d, 220, 492, "", pacManSmall, white);
            writeText(g2d, 220, 508, "", pacManSmall, white);
            writeText(g2d, 220, 524, "", pacManSmall, white);
            writeText(g2d, 220, 540, "", pacManSmall, white);
            writeText(g2d, 220, 556, "", pacManSmall, white);
            writeText(g2d, 265, 580, "Press esc to exit", pacManFont, yellow);
        }
        else if (menu.equals("settings")){
            //panel
            drawRect(g, 200, 200, 400, 400, new Color(50, 80, 255));
            //turn off buttons
            playButton.setVisible(false);
            helpButton.setVisible(false);
            settingsButton.setVisible(false);
            writeText(g2d, 246, 244, "SETTINGS MENU", pacManMed, white);
            writeText(g2d, 220, 268, "Pac-Man Battle Royale is a ", pacManSmall, white);
            writeText(g2d, 220, 284, "multiplayer (vs.) game between", pacManSmall, white);
            writeText(g2d, 220, 300, "two players.", pacManSmall, white);
            writeText(g2d, 220, 316, "", pacManSmall, white);
            writeText(g2d, 220, 332, "Controls:", pacManSmall, white);
            writeText(g2d, 230, 348, "WASD (Player 1)", pacManSmall, white);
            writeText(g2d, 230, 364, "Arrow Keys (Player 2)", pacManSmall, white);
            writeText(g2d, 230, 380, "", pacManSmall, white);
            writeText(g2d, 230, 396, "", pacManSmall, white);
            writeText(g2d, 230, 412, "", pacManSmall, white);
            writeText(g2d, 230, 428, "", pacManSmall, white);
            writeText(g2d, 230, 444, "", pacManSmall, white);
            writeText(g2d, 230, 460, "", pacManSmall, white);
            writeText(g2d, 220, 476, "", pacManSmall, white);
            writeText(g2d, 220, 492, "", pacManSmall, white);
            writeText(g2d, 220, 508, "", pacManSmall, white);
            writeText(g2d, 220, 524, "", pacManSmall, white);
            writeText(g2d, 220, 540, "", pacManSmall, white);
            writeText(g2d, 220, 556, "", pacManSmall, white);
            writeText(g2d, 265, 580, "Press esc to exit", pacManFont, yellow);
        }
        else if (menu.equals("endscreen")){
            writeText(g2d, 158, 250, "ROUND OVER", pacManMediumBigger, new Color(25, 35, 130));
            writeText(g2d, 153, 245, "ROUND OVER", pacManMediumBigger, new Color(255, 70, 150));
            writeText(g2d, 148, 240, "ROUND OVER", pacManMediumBigger, new Color(255, 214, 0));
            writeText(g2d, 259, 300, playerThatDied, pacManFont, new Color(255, 70, 150));
            writeText(g2d, 256, 297, playerThatDied, pacManFont, white);
            drawRect(g, 110, 288, 120, 4, yellow);
            drawRect(g, 570, 288, 120, 4, yellow);
            playButton.setText("Next Round");
            playButton.setLocation(100, 410);
            playButton.setVisible(true);
            helpButton.setVisible(true);
            helpButton.setLocation(100, 510);
            settingsButton.setVisible(true);
            settingsButton.setLocation(100, 610);
            drawStats(g, g2d);

        }
        else if (menu.equals("gameover")){
            writeText(g2d, 183, 250, "GAME OVER", pacManMediumBigger, new Color(25, 35, 130));
            writeText(g2d, 178, 245, "GAME OVER", pacManMediumBigger, new Color(255, 70, 150));
            writeText(g2d, 173, 240, "GAME OVER", pacManMediumBigger, new Color(255, 214, 0));
            if (player1.getScore() >= 25 && player2.getScore() >= 25){
                if (player1.getScore() == player2.getScore()){
                    writeText(g2d, 301, 300, "Players tied!", pacManFont, new Color(255, 70, 150));
                    writeText(g2d, 298, 297, "Players tied!", pacManFont, white);
                }
                else if (player1.getScore() > player2.getScore()){
                    writeText(g2d, 293, 300, "Player 1 WINS!", pacManFont, new Color(255, 70, 150));
                    writeText(g2d, 290, 297, "Player 1 WINS!", pacManFont, white);
                }
                else if (player2.getScore() > player1.getScore()){
                    writeText(g2d, 293, 300, "Player 2 WINS!", pacManFont, new Color(255, 70, 150));
                    writeText(g2d, 290, 297, "Player 2 WINS!", pacManFont, white);
                }
                
            }
            else if (player1.getScore() >= 25){
                writeText(g2d, 293, 300, "Player 1 WINS!", pacManFont, new Color(255, 70, 150));
                writeText(g2d, 290, 297, "Player 1 WINS!", pacManFont, white);
            }
            else if (player2.getScore() >= 25){
                writeText(g2d, 293, 300, "Player 2 WINS!", pacManFont, new Color(255, 70, 150));
                writeText(g2d, 290, 297, "Player 2 WINS!", pacManFont, white);
            }
            else{
                writeText(g2d, 251, 300, "How did we get here", pacManFont, new Color(255, 70, 150));
                writeText(g2d, 248, 297, "How did we get here", pacManFont, white);
            }
            drawRect(g, 110, 288, 120, 4, yellow);
            drawRect(g, 570, 288, 120, 4, yellow);
            playButton.setText("Play Again");
            playButton.setLocation(100, 410);
            playButton.setVisible(true);
            helpButton.setVisible(true);
            helpButton.setLocation(100, 510);
            settingsButton.setVisible(true);
            settingsButton.setLocation(100, 610);
            drawStats(g, g2d);
        }
        else{
            System.out.println("ERROR OCCURRED.");
        }
    }

    //draw the stats table
    private void drawStats(Graphics g, Graphics2D g2d){
        g.drawImage(statsTable, 360, 410, null);
        //P1 STATS
        int p1Wins = player1.getWins();
        int p1Score = player1.getScore();
        int p1Pellets = player1.getPelletsCollected();
        int p1Fruit = player1.getFruitsCollected();
        if (Integer.toString(p1Score).length() == 1){
            writeText(g2d, 564, 534, Integer.toString(p1Score), pacManFont, yellow);
        }
        else if (Integer.toString(p1Score).length() == 2){
            writeText(g2d, 556, 534, Integer.toString(p1Score), pacManFont, yellow);
        }
        if (Integer.toString(p1Pellets).length() == 1){
            writeText(g2d, 564, 574, Integer.toString(p1Pellets), pacManFont, yellow);
        }
        else if (Integer.toString(p1Pellets).length() == 2){
            writeText(g2d, 556, 574, Integer.toString(p1Pellets), pacManFont, yellow);
        }
        else if (Integer.toString(p1Pellets).length() == 3){
            writeText(g2d, 548, 574, Integer.toString(p1Pellets), pacManFont, yellow);
        }
        if (Integer.toString(p1Fruit).length() == 1){
            writeText(g2d, 564, 614, Integer.toString(p1Fruit), pacManFont, yellow);
        }
        else if (Integer.toString(p1Fruit).length() == 2){
            writeText(g2d, 556, 614, Integer.toString(p1Fruit), pacManFont, yellow);
        }
        if (Integer.toString(p1Wins).length() == 1){
            writeText(g2d, 564, 654, Integer.toString(p1Wins), pacManFont, yellow);
        }
        else if (Integer.toString(p1Wins).length() == 2){
            writeText(g2d, 556, 654, Integer.toString(p1Wins), pacManFont, yellow);
        }

        //P2 STATS
        int p2Wins = player2.getWins();
        int p2Score = player2.getScore();
        int p2Pellets = player2.getPelletsCollected();
        int p2Fruit = player2.getFruitsCollected();
        if (Integer.toString(p2Score).length() == 1){
            writeText(g2d, 649, 534, Integer.toString(p2Score), pacManFont, cyan);
        }
        else if (Integer.toString(p2Score).length() == 2){
            writeText(g2d, 641, 534, Integer.toString(p2Score), pacManFont, cyan);
        }
        if (Integer.toString(p2Pellets).length() == 1){
            writeText(g2d, 649, 574, Integer.toString(p2Pellets), pacManFont, cyan);
        }
        else if (Integer.toString(p2Pellets).length() == 2){
            writeText(g2d, 641, 574, Integer.toString(p2Pellets), pacManFont, cyan);
        }
        else if (Integer.toString(p2Pellets).length() == 3){
            writeText(g2d, 633, 574, Integer.toString(p2Pellets), pacManFont, cyan);
        }
        if (Integer.toString(p2Fruit).length() == 1){
            writeText(g2d, 649, 614, Integer.toString(p2Fruit), pacManFont, cyan);
        }
        else if (Integer.toString(p2Fruit).length() == 2){
            writeText(g2d, 641, 614, Integer.toString(p2Fruit), pacManFont, cyan);
        }
        if (Integer.toString(p2Wins).length() == 1){
            writeText(g2d, 649, 654, Integer.toString(p2Wins), pacManFont, cyan);
        }
        else if (Integer.toString(p2Wins).length() == 2){
            writeText(g2d, 641, 654, Integer.toString(p2Wins), pacManFont, cyan);
        }
    }

    //button presses
    public void actionPerformed(ActionEvent e) {
        // Check to see if the button was pushed
        if (e.getSource() == playButton) {
            System.out.println("Play Button Pressed");
            if (menu.equalsIgnoreCase("gameover")){
                player1.resetStats();
                player2.resetStats();
                menu = "default";
            }
            else{
                gameStartSound.stop();
                startRound.run();
            }
            playButton.setVisible(false);
            helpButton.setVisible(false);
            settingsButton.setVisible(false);
            intermissionSound.stop();
        }
        if (e.getSource() == helpButton) {
            stashedMenu = menu;
            System.out.println("Help Button Pressed");
            menu = "help";
        }
        if (e.getSource() == settingsButton) {
            stashedMenu = menu;
            System.out.println("Settings Button Pressed");
            menu = "settings";
        }
    }

    //close menus if in a button menu
    public void closeMenus(){
        if (menu.equals("help")){
            //set the menu back to default when the close button is pressed
            menu = stashedMenu;
        }
        if (menu.equals("settings")){
            //set the menu back to default when the close button is pressed
            menu = stashedMenu;
        }
    }

    //switch menu state based on passed in which player won
    public void endScreen(int playerThatDied){
        menu = "endscreen";
        intermissionSound.stop();
        intermissionSound.setFramePosition(0);
        intermissionSound.start();

        if (playerThatDied == 1){
            this.playerThatDied = "Player 1 got eaten";
        }
        else if (playerThatDied == 2){
            this.playerThatDied = "Player 2 got eaten";
        }
        else{
            this.playerThatDied = "Debug key pressed.";
        }

    }

    //set menu to gameover
    public void gameOver(){
        menu = "gameover";
        intermissionSound.stop();
        intermissionSound.setFramePosition(0);
        intermissionSound.start();
    }

    //for debug key
    public void debugMenu(){
        playButton.setVisible(false);
        helpButton.setVisible(false);
        settingsButton.setVisible(false);
    }



    //[GRAPHICS HELPERS]

    
    //draw an oval given coordinates, dimensions, and color
	private void drawOval(Graphics g, int x, int y, int width, int height, Color color) {
		g.setColor(color); // set color
		g.fillOval(x, y, width, height); // draw the oval
	}
	// draw a rect given coordinates, dimensions, and color
	private void drawRect(Graphics g, int x, int y, int length, int width, Color color) {
		g.setColor(color); // set color
		g.fillRect(x, y, length, width); // draw the rect
	}
	// writes text (using graphics2d), given location, text, font/size, and color
	private void writeText(Graphics2D g2d, int x, int y, String text, Font font, Color color) {
		g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON); // smooth text
		g2d.setFont(font);
		g2d.setColor(color);
		g2d.drawString(text, x, y);
	}
	// quad outline
	private void outlineRoundRect(Graphics2D g2d, int thickness, int roundness, int x, int y, int width, int height, Color color) {
		g2d.setColor(color);
		g2d.setStroke(new BasicStroke(thickness));
		g2d.drawRoundRect(x, y, width, height, roundness, roundness);
	}
}