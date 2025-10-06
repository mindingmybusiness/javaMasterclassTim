package Lists;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

//record Groceries(String name, String type, int count) {
//	public Groceries(String name) {
//		this(name, "DEFAULT", 1);
//	}}

public class GroceryList {
	public static Scanner sc = new Scanner(System.in);
	public static ArrayList<String> groceryList = new ArrayList<>();

	public static void main(String args[]) {
		printMenu();
		boolean flag = true;
		while(flag) {
			Scanner sc = new Scanner(System.in);
			if(sc.hasNext()){
				switch(sc.nextInt()) {
				case 1: addItems();
						break;
				case 2: removeItems();
						break;
				default: System.out.println("quitting");
				flag = false;
				}
			}
		}
		printGroceryList();
		
	}

	private static void printGroceryList() {
		groceryList.sort(Comparator.naturalOrder());
		System.out.println(groceryList);
	}

	

	private static void removeItems() {
//		if(sc.hasNext()) {
			String removeItems = sc.nextLine();
			String[] itemsToRemove = removeItems.split(", ");
			for(String items: itemsToRemove) {
				groceryList.remove(items);
//			}
		}
	}

	private static void addItems() {
		if(sc.hasNext()) {
			String addItems = sc.nextLine();
			String[] itemsToAdd = addItems.split(", ");
			for(String items: itemsToAdd) {
				groceryList.add(items);
			}
		}
	}

	private static void printMenu() {
		String block = """
				Available actions:

				0 - to shutdown

				1 - to add item(s) to list (comma delimited list)

				2 - to remove any items (comma delimited list)

				Enter a number for which action you want to do:
								""";
		System.out.println(block);
	}

}
