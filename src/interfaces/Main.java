package interfaces;

public class Main {
	
	public static void main(String args[]) {
		Bird bird = new Bird();
		Animal animal = bird;
		FlightEnabled fly = bird;
		Trackable track = bird;
		
		animal.move();
		bird.takeOff();
		bird.fly();
		fly.land();
		fly.fly();
		track.track();
		bird.track();
		
	}
	
	
	

}
