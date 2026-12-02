import java.util.Scanner;

public class AtmSimulator {
   
   static  Scanner input = new Scanner(System.in);

    static int balance = 1000;

    static void withdraw(){
        System.out.print("Enter amount to withdraw: ");
        int amount = input.nextInt();
        if(amount <= 0){
            System.out.println("negative or zero amount is invalid!");
            return ;
        }

        if(amount > balance){
            System.out.println("Insufficient balance");
        }else{
            balance -= amount;
            System.out.println("Withdraw of " + amount + " was succesful!");
        }
    }

    static void deposit(){
        System.out.print("Enter amount to deposit: ");
        int amount = input.nextInt();
        if(amount <= 0 ){
            System.out.println("negative amount or zero amount is invalid!");
            return ;
        }
        balance += amount;
        System.out.println("Deposit of " + amount + " was succesful!");
    }

    static int checkBalance(){
        return balance;
    }


    public static void main(String[] args) {

         int option;
          // Scanner input = new Scanner(System.in);

        while(true){
            System.out.println("Enter 1 to withdraw. \t2. Deposit.\t3.Check Balance.\t0. Exit");
            option = input.nextInt();
            switch (option) {
                case 1:
                    withdraw();
                    break;
                case 2:
                    deposit();
                    break;
                case 3:
                    int CurrentBalance = checkBalance();
                    System.out.println("Balance: " + CurrentBalance);
                    break;
                case 0:
                    return ;
                default:
                    System.out.println("Invalid option input");
                    break;
            }
        }
    }
}
