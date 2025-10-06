package polymorphism2;

public class Car {
	private boolean engine;
	private int cylinders;
	private String name;
	private int wheels;
	public Car(int cylinders, String name) {
		this.cylinders = cylinders;
		this.name = name;
		this.engine = true;
		this.wheels = 4;
	}
	
	public String startEngine() {
		return getClass().getSimpleName() + "'s engine is starting";
	}
	
	public String accelerate() {
		return getClass().getSimpleName()+" is accelerating";
	}
	
	public String brake() {
		return getClass().getSimpleName() + " is braking";
	}

	public int getCylinders() {
		return cylinders;
	}

	public String getName() {
		return name;
	}	
	
}

class Holden extends Car{
	public Holden(int cylinders, String name) {
		super(cylinders, name);
	}

	@Override
	public String startEngine() {
		// TODO Auto-generated method stub
		return getClass().getSimpleName() + "'s engine is starting";	}

	@Override
	public String accelerate() {
		// TODO Auto-generated method stub
		return getClass().getSimpleName()+" is accelerating";	}

	@Override
	public String brake() {
		// TODO Auto-generated method stub
		return getClass().getSimpleName() + " is braking";
	}
	
	
	
}

class Mitsubishi extends Car{
	public Mitsubishi(int cylinders, String name) {
		super(cylinders, name);
	}
	
	@Override
	public String startEngine() {
		// TODO Auto-generated method stub
		return getClass().getSimpleName() + "'s engine is starting";	}

	@Override
	public String accelerate() {
		// TODO Auto-generated method stub
		return getClass().getSimpleName()+" is accelerating";	}

	@Override
	public String brake() {
		// TODO Auto-generated method stub
		return getClass().getSimpleName() + " is braking";
	}
}
class Ford extends Car{
	public Ford(int cylinders, String name) {
		super(cylinders, name);
	}
	
	@Override
	public String startEngine() {
		// TODO Auto-generated method stub
		return getClass().getSimpleName() + "'s engine is starting";	}

	@Override
	public String accelerate() {
		// TODO Auto-generated method stub
		return getClass().getSimpleName()+" is accelerating";	}

	@Override
	public String brake() {
		// TODO Auto-generated method stub
		return getClass().getSimpleName() + " is braking";
	}
}
