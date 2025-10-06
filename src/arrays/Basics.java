package arrays;

import java.util.Arrays;

public class Basics {

	
	public static void main(String args[]) {
		int newArray[] = {1,2,3,4,5};
		
		
		for(int element:newArray) {
			System.out.print(element + " ");
		}
		
		System.out.println();
		
		System.out.println(Arrays.toString(newArray));
	}
}
