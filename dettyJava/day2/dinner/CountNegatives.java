package dettyJava.day2.dinner;
public class CountNegatives {

    public static int countNegatives(int[] collection) {
        int count = 0;
        for (int index = 0; index < collection.length; index++) {
            if (collection[index] < 0) {
                count = count + 1;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int[] nums = {5, 12, -3, 9, -7, 12, 4};

        System.out.println(countNegatives(nums));
    }
}