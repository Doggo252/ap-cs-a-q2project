import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.*;
import javax.imageio.ImageIO;

public class Fruit{
    //instance variables
    private int column, row;
    private String type;
    private BufferedImage cherry, strawberry, orange, apple, melon;
    private boolean active;
    //initialization constructor
    public Fruit(int column, int row){
        this.column = column;
        this.row = row;
        active = true;
        try {
            cherry = ImageIO.read(new File("images/cherry.png"));
            strawberry = ImageIO.read(new File("images/strawberry.png"));
            orange = ImageIO.read(new File("images/orange.png"));
            apple = ImageIO.read(new File("images/apple.png"));
            melon = ImageIO.read(new File("images/melon.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        int fruitNum = (int) (Math.random() * 5 + 1);
        if (fruitNum == 1){
            type = "Cherry";
        }
        else if (fruitNum == 2){
            type = "Strawberry";
        }
        else if (fruitNum == 3){
            type = "Orange";
        }
        else if (fruitNum == 4){
            type = "Apple";
        }
        else{
            type = "Melon";
        }
    }
    //animate
    public void animate(){
		while(true){
			//wait for .01 second
			try {
			    Thread.sleep(10);
			} catch(InterruptedException ex) {
			    Thread.currentThread().interrupt();
			}
			
			// Add move methods here
			
			//repaint the graphics drawn
			//repaint();
		}

	}

    public void drawFruit(Graphics g){
        if (active == true){
            if (type.equalsIgnoreCase("Cherry")){
			    g.drawImage(cherry, (column-1)*50, (row-1)*50, null);
		    }
            else if (type.equalsIgnoreCase("Strawberry")){
		    	g.drawImage(strawberry, (column-1)*50, (row-1)*50, null);
		    }
            else if (type.equalsIgnoreCase("Orange")){
		    	g.drawImage(orange, (column-1)*50, (row-1)*50, null);
		    }
            else if (type.equalsIgnoreCase("Apple")){
			    g.drawImage(apple, (column-1)*50, (row-1)*50, null);
		    }
            else{
			    g.drawImage(melon, (column-1)*50, (row-1)*50, null);
		    }       
        }
    }

    public int getColumn(){
        return column;
    }

    public int getRow(){
        return row;
    }

    public void fruitEaten(){
        active = false;
    }

}