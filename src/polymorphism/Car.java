package polymorphism;

public class Car {
	
	private String description;

	public Car(String description) {
		this.description = description;
	}
	
	
	public void startEngine() {
		System.out.println("Starting engine");
	}
	
	protected void runEngine() {
		System.out.println("Running engine");
	}
	
	public void drive() {
		System.out.println("Driving car ->"+ getClass().getSimpleName());
		runEngine();
	}
}

class GasPoweredCar extends Car{
	private double avgKmPerLtr;
	private int cylinders = 6;
	
	public GasPoweredCar(String description) {
		super(description);
	}

	public GasPoweredCar(String description, double avgKmPerLtr, int cylinders) {
		super(description);
		this.avgKmPerLtr = avgKmPerLtr;
		this.cylinders = cylinders;
	}

	@Override
	public void startEngine() {
		// TODO Auto-generated method stub
		System.out.println("Start engine fires up "+ cylinders + " cylinders");
	}

	@Override
	protected void runEngine() {
		// TODO Auto-generated method stub
		System.out.println("Running engine at "+ avgKmPerLtr+" speed");
	}
	
	
}

class ElectricCar extends Car{
	private double avgKmPerCharge;
	private int batterySize = 6;
	
	public ElectricCar(String description) {
		super(description);
	}

	public ElectricCar(String description, double avgKmPerLtr, int batterySize) {
		super(description);
		this.avgKmPerCharge = avgKmPerCharge;
		this.batterySize = batterySize;
	}

	@Override
	public void startEngine() {
		// TODO Auto-generated method stub
		System.out.println("Start engine fires up "+ batterySize + " batterySize");
	}

	@Override
	protected void runEngine() {
		// TODO Auto-generated method stub
		System.out.println("Running engine at "+ avgKmPerCharge+" speed");
	}
}

class HybridCar extends Car{
	private double avgKmPerCharge;
	private int cylinders = 6;
	private int batterySize;
	
	public HybridCar(String description) {
		super(description);
	}

	public HybridCar(String description, double avgKmPerLtr, int cylinders, int batterySize) {
		super(description);
		this.avgKmPerCharge = avgKmPerCharge;
		this.cylinders = cylinders;
		this.batterySize = batterySize;
	}

	@Override
	public void startEngine() {
		// TODO Auto-generated method stub
		System.out.println("Start engine fires up "+ cylinders + " batterySize is enabled");
	}

	@Override
	protected void runEngine() {
		// TODO Auto-generated method stub
		System.out.println("Running engine at "+ avgKmPerCharge +" speed");
	}
}


