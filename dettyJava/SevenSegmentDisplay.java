import java.util.Scanner;

public class SevenSegmentDisplay {

    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        while (true) {
        char[][]visualRepresentation = new char[5][4];
        boolean [] userInput = new boolean[8];

        // Fill in spaces
        for(int index = 0; index < 5; index++){
            for(int cols = 0; cols < 4; cols++){
                visualRepresentation[index][cols] = ' ';
            }
        }

        // Collect user input
        System.out.print("Enter 8 binary values: ");
        String binary8String = input.nextLine();
        for (int index = 0; index < userInput.length; index++) {
            if (binary8String.charAt(index) == '1'){
                userInput[index] = true;
            } else if(binary8String.charAt(index) == '0'){
                userInput[index] =  false;
            }
        }

        // Fill up the shape needed
        for(int index = 7; index >= 0; index--){
            switch (index) {
                case 7:
                    if(userInput[index]){
                        visualRepresentation[0][0] = '#';
                        visualRepresentation[0][1] = '#';
                        visualRepresentation[0][2] = '#';
                        visualRepresentation[0][3] = '#';
                    }
                    break;
                case 6:
                    if(userInput[index]){
                        visualRepresentation[0][3] = '#';
                        visualRepresentation[1][3] = '#';
                        visualRepresentation[2][3] = '#';
                    }
                    break;
                case 5:
                    if(userInput[index]){
                        visualRepresentation[2][3] = '#';
                        visualRepresentation[3][3] = '#';
                        visualRepresentation[4][3] = '#';
                    }
                    break;
                case 4:
                    if(userInput[index]){
                        visualRepresentation[4][0] = '#';
                        visualRepresentation[4][1] = '#';
                        visualRepresentation[4][2] = '#';
                        visualRepresentation[4][3] = '#';
                    }
                    break;
                case 3:
                    if(userInput[index]){
                        visualRepresentation[2][0] = '#';
                        visualRepresentation[3][0] = '#';
                        visualRepresentation[4][0] = '#';
                    }
                    break;
                case 2:
                    if(userInput[index]){
                        visualRepresentation[0][0] = '#';
                        visualRepresentation[1][0] = '#';
                        visualRepresentation[2][0] = '#';
                    }
                    break;
                case 1:
                    if(userInput[index]){
                        visualRepresentation[2][0] = '#';
                        visualRepresentation[2][1] = '#';
                        visualRepresentation[2][2] = '#';
                        visualRepresentation[2][3] = '#';
                    }
                    break;
                default:
                    break;
            }
        }
    
        // Display shape 
        for(char[] rows: visualRepresentation){
            for(char col: rows){
                System.out.print(col);
            }
            System.out.println();
        }
        System.out.print("Do you wish to play again? (yes/no): ");
        if(input.nextLine().equalsIgnoreCase("no")){
            System.out.println("Exiting program...");
            return ;
        }
        }


    }
    
}
