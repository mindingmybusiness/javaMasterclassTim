package Lists;

import java.util.ArrayList;

public class ExamplesOfList {
	
	public static void main(String args[]) {
		ArrayList<Integer> alist = new ArrayList<>();
		
		alist.add(1);
		alist.add(2);
		alist.add(3);
		
		alist.forEach(System.out::println);
		
		
	}
	

}
