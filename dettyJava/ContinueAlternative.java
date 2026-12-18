public class ContinueAlternative {
    public static void main(String[] args) {
        int x = 1;

        while (x <= 10) {
            if (x != 5) {
                System.out.print(x + " ");
            }
            x = x + 1;
        }

        System.out.println();
        System.out.println("Skipped 5 without continue");
    }
}
