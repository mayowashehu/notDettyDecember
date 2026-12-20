import java.util.Random;

public class DiceRoller {
    
 static int [] diceSum = new int[13];
  static   Random generateNumber = new Random();
    public static void rollDice(){
        int firstDice = generateNumber.nextInt(6) + 1;
        int secondDice = generateNumber.nextInt(6) + 1;
        int sum = firstDice + secondDice;

        diceSum[sum] +=1;
        //System.out.println( Arrays.toString(diceSum));
    }


    public static void main(String[] args){
        for(int index = 1; index <= 36000000; index++){
            rollDice();
        }
        System.out.printf("%-15s%-10s%n", "Dice Rolled", "Tally");

        for(int index = 2; index < 13; index++){
            System.out.printf("%-15d%-10d%n", index, diceSum[index]);
        }


    }
}
