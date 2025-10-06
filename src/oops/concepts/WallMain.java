package oops.concepts;

public class WallMain {
	public static void main(String args[]) {
		Wall wall = new Wall(15,10);
		System.out.println(wall.getArea());
		wall.setHeight(-10);
		System.out.println(wall.getHeight());
		Wall wall2 = new Wall();
		System.out.println(wall2.getHeight());
		System.out.println(wall2.getWidth());
		System.out.println(wall2.getArea());
	}

}
