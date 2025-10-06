package arrays;

import java.util.Scanner;

public class MinElement {
	static Scanner sc = new Scanner(System.in);
	
	public static void main(String[] args) {
		
	}
	
	public static int readInteger() {
		
		int numOfElements = sc.nextInt();
		return numOfElements;
	}
	
	public static int[] readElements(int len) {
		int[] myArray = new int[len];
//		Scanner sc = new Scanner(System.in);
		for(int i=0;i<len;i++) {
			myArray[i] = sc.nextInt();
		}
		
		return myArray;
	}
	
	public static int findMin(int[] array) {
		int min = array[0];
		for(int i=1;i<=array.length-1;i++) {
			if(min > array[i]) {
				int temp = min;
				min = array[i];
				array[i] = temp;
			}
		}
		return min;
	}


}
