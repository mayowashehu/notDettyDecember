import java.util.Scanner;

public class CinemaSeatChart {
    
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        char[][] seatChart = new char[4][5];
        // Fill all seats to be available
        for(int row =0; row < 4; row++){
            for(int col=0; col < 5; col++){
                seatChart[row][col] = 'O';
            }
        }
        System.out.println("Cinema Seating Chart\n");

        for(char[]row: seatChart){
            for(char col: row){
                System.out.printf("%s\s", col);
            }
            System.out.println();
        }

        System.out.print("Enter row number: ");
        int rowInput = input.nextInt();
        System.out.print("Enter column number: ");
        int colInput = input.nextInt();

        if(seatChart[rowInput - 1][colInput - 1] == 'X'){
            System.out.println("Seat alreday taken!");
            return ;
        }else{
            seatChart[rowInput - 1][colInput - 1]= 'X';
        };


        System.out.println("\n Updated Seating Chart: ");
        for(char[]row: seatChart){
            for(char col: row){
                System.out.printf("%s\s", col);
            }
            System.out.println();
        }

    }
}
