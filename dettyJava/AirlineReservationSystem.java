import java.util.Scanner;

public class AirlineReservationSystem {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to the Airline Reservation System");
        System.out.println("AIRCRAFT FRONT");

        //Fill defaut to available
        char[][] seats = new char[6][4];
        for(int row=0; row<6; row++){
            for(int col =0; col < 4; col++){
                seats[row][col] = 'O';
            }
        }

        // Print default seat
        System.out.println("\tA\sB\sC\sD");
        int count = 1;
        for(char[]row: seats){
            System.out.printf("Row %d \s", count);
            for(char col: row){
                System.out.printf("%s\s", col);
            }
            System.out.println();
            count++;
        }

        // update seat
        System.out.print("Enter Row Number: ");
        int rowInput = input.nextInt();
        input.nextLine();
        System.out.print("Enter Seat Letter:" );
        String seatLetter = input.nextLine();

        switch (seatLetter) {
            case "A":
                seats[rowInput - 1][0]='X';
                break;
            case "B":
                seats[rowInput - 1][1]='X';
                break;
            case "C":
                seats[rowInput - 1][2]='X';
                break;
            case "D":
                seats[rowInput - 1][3]='X';
                break;
            default:
                break;
        }

        // display updated seat
        System.out.println("Updated Seating Arrangemnet: ");
        System.out.println("\tA\sB\sC\sD");
         count = 1;
        for(char[]row: seats){
            System.out.printf("Row %d \s", count);
            for(char col: row){
                System.out.printf("%s\s", col);
            }
            System.out.println();
            count++;
        }

    }

}
