package Lists;

import java.util.ArrayList;
import java.util.List;

public class ArrList {
	
	public static void main(String args[]) {
		String[] items  = {"apples","oranges","lemons"};
		List<String> list = List.of(items);
		System.out.println(list);
		System.out.println(list.getClass().getName());
		
		ArrayList<String> grocery = new ArrayList<>(list);
		grocery.add("butter");
		System.out.println(grocery);
		
		ArrayList<String> moreGroceries = new ArrayList<>();
		moreGroceries.add("toothpaste");
		moreGroceries.add(0, "milk");
		
		grocery.addAll(moreGroceries);
		System.out.println(grocery);
		
		
	}

}
