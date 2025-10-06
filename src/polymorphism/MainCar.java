package polymorphism;

public class MainCar {
	
	public static void main(String args[]) {
//		Car car = new Car("2025 blue ferrari");
//		runRace(car);
//		Car ferrari = new GasPoweredCar("2022 blue ferrari");
//		runRace(ferrari);
		
		
		Car tesla = new ElectricCar("2022 Red tesla", 568, 75);
		runRace(tesla);
		
		Car ferrari = new HybridCar("2022 Red tesla", 568, 75, 5);
		runRace(ferrari);
	}
	

	public static void runRace(Car car) {
		car.startEngine();
		car.drive();
		
	}
}
