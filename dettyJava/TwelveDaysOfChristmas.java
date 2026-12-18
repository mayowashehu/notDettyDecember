package dettyJava;

public class TwelveDaysOfChristmas {
    public static void main(String[] args) {
        int day = 1;

        while (day <= 12) {
            String word = "";

            switch (day) {
                case 1: word = "first"; break;
                case 2: word = "second"; break;
                case 3: word = "third"; break;
                case 4: word = "fourth"; break;
                case 5: word = "fifth"; break;
                case 6: word = "sixth"; break;
                case 7: word = "seventh"; break;
                case 8: word = "eighth"; break;
                case 9: word = "ninth"; break;
                case 10: word = "tenth"; break;
                case 11: word = "eleventh"; break;
                case 12: word = "twelfth"; break;
            }

            System.out.println("On the " + word + " day of Christmas, my true love sent to me");

            switch (day) {
                case 12:
                    System.out.println("Twelve drummers drumming,");
                case 11:
                    System.out.println("Eleven pipers piping,");
                case 10:
                    System.out.println("Ten lords a-leaping,");
                case 9:
                    System.out.println("Nine ladies dancing,");
                case 8:
                    System.out.println("Eight maids a-milking,");
                case 7:
                    System.out.println("Seven swans a-swimming,");
                case 6:
                    System.out.println("Six geese a-laying,");
                case 5:
                    System.out.println("Five golden rings,");
                case 4:
                    System.out.println("Four calling birds,");
                case 3:
                    System.out.println("Three French hens,");
                case 2:
                    System.out.println("Two turtle doves, and");
                case 1:
                    System.out.println("A partridge in a pear tree.");
            }

            System.out.println("");
            day = day + 1;
        }
    }

}
