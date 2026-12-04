public class Fibonacci {

    public static void main(String[] args) {
        int first = 0;
        int second = 1;
        System.out.println(first);
        System.out.println(second);

        int next = first + second;
        while (next <= 100) {
            System.out.println(next);
            first = second;
            second = next;
            next = first + second;
        }
    }
}