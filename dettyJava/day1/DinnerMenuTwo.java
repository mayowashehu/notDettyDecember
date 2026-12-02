import java.util.Scanner;

public class DinnerMenuTwo {
   static void processCalculations(int NumberPeople, String PizzaName){
    int ToPurchase = 0;
    int PizzaPrice = 0;
    int remainder = 0;
    int slices =0;
    int price = 0;
    

    switch(PizzaName){
        case "Sapa Size":
            slices = 4;
            PizzaPrice = 2500;
            break;
        case "Small Money":
            slices = 6;
            PizzaPrice = 2900;
            break;
        case "Big boys":
            slices = 8;
            PizzaPrice = 4000;
            break;
        case "Odogwu":
            slices = 12;
            PizzaPrice = 5200;
            break;
        default:
            System.out.println("Invalid Pizza name");
            return;
    }

        double purchase = Math.ceil((double)NumberPeople / slices);
        ToPurchase = (int)purchase;
        remainder = (ToPurchase * slices) - NumberPeople;
        price = PizzaPrice * ToPurchase;

        System.out.printf("Number of boxes to buy = %d boxes%nNumber left over slices after serving = %d slices.%nPrice = %d", ToPurchase, remainder, price);

   }

   static void getOrderOutput(){
     Scanner input = new Scanner(System.in);
    System.out.print("Enter the number of people for Pizza: ");
    int NumberPeople = input.nextInt();
    input.nextLine();
    System.out.print("Enter Pizza type: ");
    String PizzaName = input.nextLine();

    processCalculations(NumberPeople, PizzaName);
   }

   public static void main (String[] args){
    getOrderOutput();
   } 
}



