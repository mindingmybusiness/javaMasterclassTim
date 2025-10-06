package composition;

public class MainSmartKitchen {
	
	public static void main(String args[]) {
		SmartKitchen smart = new SmartKitchen();
		
		
		smart.getDishWasher().setHasWorkToDo(true);
		smart.getIceBox().setHasWorkToDo(true);
		smart.getBrewMaster().setHasWorkToDo(true);
		smart.getDishWasher().doDishes();
		smart.getIceBox().orderFood();
		smart.getBrewMaster().brewCoffee();
	}

}
