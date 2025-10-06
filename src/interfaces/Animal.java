package interfaces;

interface FlightEnabled{
	double MILES_TO_KMS = 1.60934;
	double KMS_TO_MILES = 0.621371;
	
	public abstract void takeOff();
	abstract void land();
	void fly();
}
interface Trackable{
	void track();
}

public abstract class Animal {
	
	public abstract void move();

}
