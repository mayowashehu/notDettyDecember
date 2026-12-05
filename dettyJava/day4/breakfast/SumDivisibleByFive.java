public class SumDivisibleByFive {
    
    static int SumDivisibles(){
        int sum = 0;
        for(int count = 5; count <= 100; count+=5){
            sum+=count;
        }
        return  sum;
    }
    public static void main(String[] args){
        System.out.println(SumDivisibles());
    }
}
