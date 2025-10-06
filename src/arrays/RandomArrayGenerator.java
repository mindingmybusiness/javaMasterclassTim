package arrays;

import java.util.Arrays;
import java.util.Random;

public class RandomArrayGenerator {

	
	public static void main(String args[]) {
		System.out.println(Arrays.toString(getRandomArray(10)));
		int[] secArray = getRandomArray(8);
		Arrays.sort(secArray);
		System.out.println(Arrays.toString(secArray));
		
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
