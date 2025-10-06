package Lists;

import java.util.ArrayList;

record GroceryItem(String name, String type, int count) {
	public GroceryItem(String name) {
		this(name, "DAIRY", 1);
	}

	@Override
	public String toString() {
		return count + " " + type.toUpperCase()+" "+ name;
	}
	
}
public class AList {
	
	public static void main(String args[]) {
		ArrayList<GroceryItem> groceryList = new ArrayList<>();
		groceryList.add(new GroceryItem("oranges", "PRODUCE", 6));
		groceryList.add(new GroceryItem("Apples","PRODUCE", 4));
		groceryList.add(new GroceryItem ("butter"));
		
		System.out.println(groceryList);
	}

}
