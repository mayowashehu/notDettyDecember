import java.util.Scanner;

public class Maggi12DaysOfChristmas {
    static String [] christmasMenu = {"Fufu with egusi", "Two gizdodo", "Three Party Jollof", "Four peppered turkey", "Five meat pies", "Six plates of fried rice", "Seven portions of moimoi", "Eight pieces of suya", "Nine pieces of akara", "Ten puffs-puffs", "Eleven portions of Ofada rice", "Twelve pieces of grilled chicken"};
    static String [] numberInWords = {"first", "second","third", "forth", "fifth", "sixth", "seventh", "eigth", "ninth", "tenth", "eleventh", "twelveth"};

    static String numberInwords(int num){
        return numberInWords[num - 1];
    }

    static String generateStanzas(int num){
         if (num == 0){
            System.out.println("Exiting program...");
            return "";
            }else if(num < 1 || num > 12){
            System.out.println("Option should only be between 1 and 12.");
            return "";
            }
        System.out.println("On the " + numberInwords(num) + " day of christmas, my MAGGI gave to me: ");
        String lyricsOutput = "";
        for(int index = num-1; index >= 0; index-- ){
            if(index == 0 && num != 1){
                lyricsOutput+="And ";
                lyricsOutput+=christmasMenu[index];
                lyricsOutput+=".\n";
                break;
            }

             if(index == 0 && num == 1){
                lyricsOutput+=christmasMenu[index];
                lyricsOutput+=".\n";
                break;
            }

            lyricsOutput+=christmasMenu[index];
            lyricsOutput+=",\n";
        }
        return lyricsOutput;
    }

    static Scanner input = new Scanner(System.in);
    public static void StartProgram(){
        while(true){
            System.out.println("\n\t===> THE MAGGI CHRISTMAS MENU <=====\n");
            String menuOutput = "";
            for(int index = 0; index < christmasMenu.length; index++){
                menuOutput+=index+1;
                menuOutput+=".";
                menuOutput+=christmasMenu[index];
                menuOutput+="\t";
                if ((index+1) % 5 == 0) {
                    menuOutput+="\n";
                }
                
                if(index + 1 == christmasMenu.length){
                    menuOutput+="0. Exit\n";
                }
            }
            System.out.println(menuOutput);
            System.out.print("\nEnter option: ");
            int option = input.nextInt();
            input.nextLine();
            String stanzas = generateStanzas(option);
            if (stanzas.isEmpty()){
                return ;
            }
            System.out.println(stanzas);

            System.out.print("Do you wish to continue: (yes/no ?) ");
            String isContinue = input.nextLine();
            if(isContinue.equalsIgnoreCase("no")){
                 System.out.println("Exiting program ...");
                return ;
            }
            
        }
    }

    public static void main(String[] args){
        StartProgram();
    }
}
