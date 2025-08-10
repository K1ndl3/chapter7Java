package p1;

import java.util.EnumSet;
import java.util.Random;

public class prob1 {

	public static void main(String[] args) {
		Random rand = new Random();
		int arr[] = new int[10];
		for (int i = 0; i < 10; i++) {
			arr[i] = rand.nextInt();
		}
		System.out.println("Element at even index: ");
		for(int i = 0; i < arr.length; i++) {
			if (i % 2 == 0) {
				System.out.print(arr[i] + " ");
			}
		}
		System.out.println();
		System.out.println("Even elements: ");
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] % 2 == 0) {
				System.out.print(arr[i] + " ");
			}
		}
		System.out.println();
		System.out.println("Reverse elements: ");
		for (int i = arr.length - 1; i >= 0; i--) {
			System.out.print(arr[i] + " ");
		}
		System.out.println();
		System.out.println("First and last: ");
		System.out.print(arr[0] + " " + arr[9]);

	}

}
