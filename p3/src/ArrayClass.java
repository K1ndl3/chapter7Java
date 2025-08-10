public class ArrayClass {
    int[] nums;
    ArrayClass(int[] arr) {
        this.nums = arr;
    }

    public int[] getMaxMin() {
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > max) {
                max = nums[i];
            }
            if (nums[i] < min) {
                min = nums[i];
            }
        }
        int[] answer = {max, min};
        return answer;
    }
}
