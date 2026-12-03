public class Pellet{
    //instance variables
    private int xCoordinate, yCoordinate;
    private boolean filled;
    //initialization constructor
    public Pellet(int xCoordinate, int yCoordinate, boolean filled){
        this.xCoordinate = xCoordinate;
        this.yCoordinate = yCoordinate;
		this.filled = filled;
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
}