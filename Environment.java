public class Environment{
    private int xCoordinate, yCoordinate;
	private boolean filled;
    //initialization constructor
    public Environment(int xCoordinate, int yCoordinate, boolean filled){
        this.xCoordinate = xCoordinate;
        this.yCoordinate = yCoordinate;
		this.filled = filled;
    }
	
	public boolean getFilledTile(){
		return filled;
	}
}