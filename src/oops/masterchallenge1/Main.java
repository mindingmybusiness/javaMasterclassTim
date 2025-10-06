package oops.masterchallenge1;

public class Main {
	
	public static void main(String args[]) {
//		Item coke = new Item("drink", "coke", 1.50);
//		
//		coke.printItem();
//		coke.setSize("LARGE");
//		coke.printItem();
//		
//		Item avocado = new Item("topping", "Avocado", 1.0);
//		avocado.printItem();
		
//		Burger burger = new Burger("regular", 4.0);
//		burger.addToppings("BAcon", "CHEESE", "Mayo");
//		burger.printItem();
		
		MealOrder regMeal = new MealOrder();
		regMeal.addBurgerToppings("CHEESE", "Mayo", "Bacon");
		regMeal.setDrinkSize("LARGE");
		regMeal.printItemizedList();
		
//		MealOrder secOrder = new MealOrder("Turkey", "7-up", "Chili");
//		secOrder.addBurgerToppings("CHEESE", "Mayo", "Lettuce");
//		secOrder.setDrinkSize("SMALL");
//		secOrder.printItemizedList();
		
//		MealOrder deluxe = new MealOrder("Deluxe", "7-up", "chili");
//		deluxe.addBurgerToppings("Avocado", "Beacon", "Lettuce", "cheese", "mayo");
//		deluxe.setDrinkSize("Small");
//		deluxe.printItemizedList();
	}
	
}
