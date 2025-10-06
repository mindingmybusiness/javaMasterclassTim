package encapsulation;

public class MainPlayer {

	
	public static void main(String args[]) {
		Player tim = new Player("Tim", 200, "Sword");
		System.out.println("Initial health: " + tim.healthRemaining());
	}
}
