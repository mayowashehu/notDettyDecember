import java.util.Arrays;
import java.util.Scanner;

public class TicTacToe {
    static Scanner input = new Scanner(System.in);

    static String [][] board = {
        {"1", "2", "3"},
        {"4", "5", "6"},
        {"7", "8", "9"}
    };

    static boolean isGameComplete(){
        boolean message = true;
        for(String[]rows: board){
            for(String columns: rows){
                if(columns != "X" && columns !="O"){
                    message = false;
                }
            }
        }
        return message;
    }
    
    static boolean alternate = false;

    static void displayBoard(){
        int rowIndex = 1;
        for(String [] row: board){
        String columnOutput = "";
        for(int index =0; index < row.length; index++){
            columnOutput+=row[index];
            if(index == 0 || index == 1){
                columnOutput+="\s|\s";
            }
        }
        System.out.println();
        columnOutput+="\n";
        System.out.println(columnOutput);
        if (rowIndex !=3){
            System.out.println("---+---+---");
        };
        rowIndex++;
        }
    }

    static String alternatePlayer(){
        
        alternate = !alternate;
        if(alternate){
            return "X";
        }
        return "O";
    }

    static void playersPlay(String player, int move){
        switch (move) {
            case 1:
                if(board[0][0] != "O" && board[0][0] != "X"){
                    board[0][0] = player;
                }else{
                    System.out.println("Position taken, choose another position");
                }
                break;
            case 2:
                if(board[0][1] != "O" && board[0][1] != "X"){
                    board[0][1] = player;
                }else{
                    System.out.println("Position taken, choose another position");
                }
                break;
            case 3:
                if(board[0][2] != "O" && board[0][2] != "X"){
                    board[0][2] = player;
                }else{
                    System.out.println("Position taken, choose another position");
                }
                break;
            case 4:
                if(board[1][0] != "O" && board[1][0] != "X"){
                    board[1][0] = player;
                }else{
                    System.out.println("Position taken, choose another position");
                }
                break;
            case 5:
                if(board[1][1] != "O" && board[1][1] != "X"){
                    board[1][1] = player;
                }else{
                    System.out.println("Position taken, choose another position");
                }
                break;
            case 6:
                if(board[1][2] != "O" && board[1][2] != "X"){
                    board[1][2] = player;
                }else{
                    System.out.println("Position taken, choose another position");
                }
                break;
            case 7:
                if(board[2][0] != "O" && board[2][0] != "X"){
                    board[2][0] = player;
                }else{
                    System.out.println("Position taken, choose another position");
                }
                break;
            case 8:
                if(board[2][1] != "O" && board[2][1] != "X"){
                    board[2][1] = player;
                }else{
                    System.out.println("Position taken, choose another position");
                }
                break;
            case 9:
                if(board[2][2] != "O" && board[2][2] != "X"){
                    board[2][2] = player;
                }else{
                    System.out.println("Position taken, choose another position");
                }
                break;
            default:
                System.out.println("only numbers between 1 - 9 is available");
                break;
        }
    }
    
    static void playGame(){
        displayBoard();
        String player = alternatePlayer();
        System.out.printf("Player %s(\"Enter any available number form the board to execute your move\"): ", player);
        int move = input.nextInt();
        input.nextLine();
        playersPlay(player, move);
        System.out.println();
    }
    public static void main(String[] args){

    do {
        playGame();
    } while (!isGameComplete());

    }
}
