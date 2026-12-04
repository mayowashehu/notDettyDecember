package dettyJava.day2.dinner;
public class SecondLargest {

    public static int secondLargest(int[] collection) {
        int biggest = collection[0];
        for (int index = 0; index < collection.length; index++) {
            if (collection[index] > biggest) {
                biggest = collection[index];
            }
        }

        int second = Integer.MIN_VALUE;
        for (int index = 0; index < collection.length; index++) {
            if (collection[index] != biggest && collection[index] > second) {
                second = collection[index];
            }
        }
        return second;
    }

    public static double secondLargest(double[] collection) {
        double biggest = collection[0];
        for (int index = 0; index < collection.length; index++) {
            if (collection[index] > biggest) {
                biggest = collection[index];
            }
        }

        double second = -999999999;
        for (int index = 0; index < collection.length; index++) {
            if (collection[index] != biggest && collection[index] > second) {
                second = collection[index];
            }
        }
        return second;
    }

    public static void main(String[] args) {
        int[] nums = {5, 12, -3, 9, -7, 12, 4};
        double[] decimals = {2.5, 8.1, 3.3};

        System.out.println(secondLargest(nums));
        System.out.println(secondLargest(decimals));
    }
}