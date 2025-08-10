package p2;

import java.util.Arrays;

public class ArrayClass {
	private int values[];
	
	
	public ArrayClass(int[] initialValues) { values = initialValues; }
	public ArrayClass swapFirstAndLast() {
		int temp = values[0];
		int size = values.length;
		values[0] = values[size-1];
		values[size-1] = temp;
		this.printArray();
		return this;
	}
	public ArrayClass rightShift() {
		int size = values.length;
		int last = values[size - 1];
		values[size - 1] = values[0];
		for (int i = size - 1; i > 0; i--) {
			values[i] = values[i-1];
		}
		values[0] = last;
		return this;
	}
	public void printArray() {
		for (int i = 0; i < values.length; i++) {
			System.out.print(values[i] + " ");
		}
		System.out.println();
	}
	
	public boolean checkEquals(int[] arr) {
		return Arrays.equals(values, arr);
	}
	
}
