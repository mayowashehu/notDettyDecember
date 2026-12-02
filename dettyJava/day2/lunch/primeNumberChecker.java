
public class primeNumberChecker {
   
    static boolean isPrimeNumber(int number) {
        boolean result = false;
        if (number <= 1){
            result = false;
        }else if (number == 2 || number == 3){
            result = true;
        }else{
         double squareRoot = Math.round( Math.sqrt(number));
         int targetNumber = (int)squareRoot;

         for(int counter = 2; counter <= targetNumber; counter ++){
            if(number % counter != 0){
                result = true;
            }else{
                result = false;
                break;
            }
         }
        }
                                                
        for(int numbers = 2; numbers < number; numbers++){
             if (numbers == 2){
                System.out.printf("%d is a prime number.%n", numbers);                
            }
            double squareRoot = Math.round( Math.sqrt(numbers));
            int targetNumber = (int)squareRoot;
            for(int counter = 2; counter <= targetNumber; counter++){
               
                if (numbers % counter == 0  ){       
                    break;
                }else if(numbers % counter != 0 && counter == targetNumber){
                     System.out.printf("%d is a Prime number.%n", numbers);   
                }
            }
        }

        return result;
    }



    public static void main (String[] args){
        boolean result = isPrimeNumber(10);
        System.out.println(result);
    }
}
