package arrays;

import java.util.Scanner;

public class SortArray {
	
	public static void main(String args[]) {
				
	}
	
	public static int[] getIntegers(int size) {
		int[] array = new int[size];
		Scanner sc = new Scanner(System.in);
		for(int i=0;i<size;i++) {
			array[i] = sc.nextInt();
		}
		return array;
	}

	public static void printArray(int[] array) {
		for(int i=0;i<= array.length-1;i++) {
			System.out.println("Element "+ i+ " contents "+array[i]);
		}
	}
	
	public static int[] sortIntegers(int[] array) {
		for(int i=0;i<=array.length-1;i++) {
			for(int j =0;j<=array.length-2;j++) {
				if(array[j] < array[j+1]) {
					int temp = array[j+1];
					array[j+1] = array[j];
					array[j] = temp;
				}
			}	
		}
		return array;
	}
}
