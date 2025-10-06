package oops.Inheritance;

public class Main {
	
	public static void main(String args[]) {
		
		Animal animal = new Animal("Generic Animal", "Huge", 400);
		DoAnimalStuff(animal, "100");
		Dog mutt = new Dog();
		DoAnimalStuff(mutt, "fast");
	}
	
	
	public static void DoAnimalStuff(Animal animal, String speed) {
		animal.makeNoise();
		animal.move(speed);
		System.out.println(animal);
		System.out.println("----------");
	}

}
