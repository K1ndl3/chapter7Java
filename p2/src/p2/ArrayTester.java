package p2;

public class ArrayTester {

	public static void main(String[] args) {
		int[] nums = {1,2,3,4,5,6,7};
		int[] numsSwapped = {7,2,3,4,5,6,1};
		int[] shiftRight = {7,1,2,3,4,5,6};
		ArrayClass numsArray = new ArrayClass(nums);
		System.out.println("Current array: ");
		numsArray.printArray();
		
		System.out.println("Swapped last and first: ");
		System.out.println(numsArray.swapFirstAndLast().checkEquals(numsSwapped));
		// revert the swap
		numsArray.swapFirstAndLast();
		System.out.println(numsArray.rightShift().checkEquals(shiftRight));
		

	}

}
