package oops.concepts;

public class Point {
	
	private int x;
	private int y;
	
	public Point() {
		this(0,0);
	}
	
	public Point(int x, int y) {
		this.x = x;
		this.y = y;
	}

	public int getX() {
		return x;
	}

	public int getY() {
		return y;
	}

	public void setX(int x) {
		this.x = x;
	}

	public void setY(int y) {
		this.y = y;
	}
	
	public double distance() {
		return distance(0,0);
	}
	
	public double distance(Point p) {
		double distance = distance(p.x, p.y);
		return distance;
	}
	
	public double distance(int x1, int y1) {
		double distance = Math.sqrt(Math.pow((this.x - x),2)+ Math.pow((this.y - y),2));
		return distance;
	}
	
	
	

}
