import java.util.Scanner;

public class GuessTheNumber {
    static Scanner input = new Scanner(System.in);

    static void GuessGame(){
        int secretNumber = 9;
        System.out.print("Guess the number: ");
        int guess = input.nextInt();

        do {
            if(guess == secretNumber){
                 System.out.println("Bravo! You got the secret number!");
                break;
            }else if(guess > secretNumber){
                System.out.println("Your guess is too high from the secret number!");
            }else {
                System.out.println("Your guess is too low from the secret number!");
            }
            System.out.print("Guess the number: ");
            guess = input.nextInt();
        } while (guess != secretNumber);
    }

    public static void main(String[] args) {
        GuessGame();
    }
}
