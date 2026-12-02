
public class Breakfast{

    static boolean isInLove(int flower1, int flower2){
        if((flower1 % 2 == 0 || flower2 % 2 == 0) && (flower2 % 2 != 0 || flower1 % 2 != 0)){
            return true;
        }else{
            return false;
        }
    }
    public static void main (String[] args){
        System.out.println(isInLove(1, 2));
    }
}