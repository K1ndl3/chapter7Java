public class App {
    public static void main(String[] args) throws Exception {
        int[] ex = {1,3,54,5,1,123123};
        ArrayClass newArr = new ArrayClass(ex);
        int[]minMax = newArr.getMaxMin();
        for (int i = 0; i < 2; i++) {
            System.out.print(minMax[i] + " ");
        }
    }
}
