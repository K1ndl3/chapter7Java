public class App {
    public static void main(String[] args) throws Exception {
        int[] nums = {42, 7, 85, 13, 66, 29, 91, 3, 58, 74};
        System.out.println("The difference is: " + sumWithoutSmallest(nums));
    }

    public static int sumWithoutSmallest(int[] arr) {
        int min = Integer.MAX_VALUE;
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
            sum += arr[i];
        }
        return sum - min;

    }
}
