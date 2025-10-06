package arrays;

import java.util.Arrays;
import java.util.Random;

public class DescendingSortArray {

	
	public static void main(String args[]) {
		int[] newArray = getRandomArray(10);
		
		//int[] sortedArray = new int[10];
		System.out.println(Arrays.toString(newArray));
		for(int i=0;i<=newArray.length-1;i++) {
			for(int j =0;j<=newArray.length-2;j++) {
				if(newArray[j] < newArray[j+1]) {
					int temp = newArray[j+1];
					newArray[j+1] = newArray[j];
					newArray[j] = temp;
				}
			}
				
		}
		
		System.out.println(Arrays.toString(newArray));
		
	}
	
	public static int[] getRandomArray(int len) {
		Random random = new Random();
		int[] randomArray = new int[len];
		
		for(int i=0;i<=len-1;i++) {
			randomArray[i] = random.nextInt(100);
		}
		
		return randomArray;
	}
}
