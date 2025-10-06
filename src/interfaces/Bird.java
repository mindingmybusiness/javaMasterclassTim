package interfaces;

public class Bird extends Animal implements FlightEnabled, Trackable {

	@Override
	public void move() {
		System.out.println("Inside "+ this.getClass().getSimpleName() );
		
	}

	@Override
	public void track() {
		// TODO Auto-generated method stub
		System.out.println("This is track method from trackable Interface");
		
	}

	@Override
	public void takeOff() {
		// TODO Auto-generated method stub
		System.out.println("This is takeOffMethod from flight interface");
		
	}

	@Override
	public void land() {
		// TODO Auto-generated method stub
		System.out.println("This is land from flight interface");

	}

	@Override
	public void fly() {
		// TODO Auto-generated method stub
		System.out.println("This is fly from flight interface");

	}

}
