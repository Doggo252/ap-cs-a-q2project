//imports
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.concurrent.ExecutionException;
import java.io.File;

public class Menu implements ActionListener {
    // instance variables
    private boolean state;
    private JButton playButton;
    private JButton settingsButton;
    private JButton helpButton;
    private Color black, white, background, foreground, yellow;
    private Runnable startGame;
    private Font pacManFont;

    public Menu(Screen screen, Runnable startGame) {
        black = new Color(0, 0, 0);
        white = new Color(255, 255, 255);
        background = new Color(8, 8, 30);
        foreground = new Color(255, 214, 0);
        yellow = new Color(255, 214, 0);
        this.startGame = startGame;

        //button font
        try {
            pacManFont = Font.createFont(Font.TRUETYPE_FONT, new File("PacManFont.ttf"));
        }
        catch(Exception e){
            pacManFont = new Font("Monospaced", Font.BOLD, 18);
        }
        
        pacManFont = pacManFont.deriveFont(16f);

        //button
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
    }

    public void animate() {
    }

    public void updateMenu() {
    }

    public void drawMenu(Graphics g) {
        g.setColor(black);
    }

    public void actionPerformed(ActionEvent e) {
        // Check to see if the button was pushed
        if (e.getSource() == playButton) {
            System.out.println("BUTTON!!!");
            startGame.run();
        }
    }
}