package encapsulation;

public class Player {
	
	private String fullName;
	private int healthPercentage;
	private String weapon;
	
	
	public Player(String name) {
		
		this(name, 100, "Sword");
	}


	public Player(String name, int health, String weapon) {
		this.fullName = name;
		if(health<=0) {
			this.healthPercentage = 1;
		}else if(health >=100) {
			this.healthPercentage = 100;
		}else {
			this.healthPercentage = health;
		}
		this.weapon = weapon;
		
	}
	
	public void loseHealth(int damage) {
		healthPercentage = healthPercentage-damage;
		if(healthPercentage <0) {
			System.out.println("Player knocked out");
		}
	}
	
	public int healthRemaining() {
		return healthPercentage;
	}
	
	public void restoreHealth(int extraHealth) {
		healthPercentage = healthPercentage+extraHealth;
		if(healthPercentage >100) {
			System.out.println("Player restored 100%");
			healthPercentage = 100;
			
		}
	}
	
	

}
