package composition;

public class Wall {
	
	private String direction;

	public Wall(String direction) {
		this.direction = direction;
	}

	public String getDirection() {
		return direction;
	}	
	
	public void printDirection() {
		System.out.println(this.direction);
	}

}
