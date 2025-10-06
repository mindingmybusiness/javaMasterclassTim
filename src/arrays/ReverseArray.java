package arrays;

import java.util.Arrays;
import java.util.Random;

public class ReverseArray {
	
	public static void main(String[] args) {
		int[] myArray = getRandomArray(6);
		System.out.println(Arrays.toString(myArray));
		reverseArray(myArray);
	}
	
	
	public static int[] getRandomArray(int len) {
		Random random = new Random();
		int[] randomArray = new int[len];
		
		for(int i=0;i<=len-1;i++) {
			randomArray[i] = random.nextInt(100);
		}
		
		return randomArray;
	}
	
	public static void reverseArray(int[] array) {
		int start = 0;
		int end = array.length-1;
		
		System.out.println("Array = " + Arrays.toString(array));
		
		while(start < end) {
			int temp = array[start];
			array[start] = array[end];
			array[end] = temp;
			
			start++;
			end--;
		}
		
		System.out.println("Reversed array = " + Arrays.toString(array));
	}
	
}
