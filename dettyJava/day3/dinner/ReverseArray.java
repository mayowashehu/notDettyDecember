import java.util.Arrays;

public class ReverseArray {
    static  int [] Reverse (int[] collection){
        int rightIndex = collection.length - 1;
        int leftIndex = 0; 
        int left;
        int right = collection[rightIndex];
        int temp= right;
        
        for ( int index = 0; index < collection.length; index++ ){
            if(leftIndex == rightIndex){
                continue;
            }
            temp = collection[leftIndex];
            collection[leftIndex] = collection[rightIndex];
            collection[rightIndex] = temp;
            leftIndex++;
            rightIndex--;
        }
        return collection;
    }
    public static  void main (String[] args){
        int[] collection ={1, 2, 3, 4, 5, 6, 7};

        int [] result = Reverse(collection);

        System.out.print(Arrays.toString(result));
    }
}
