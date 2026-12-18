import java.util.Arrays;

public class sortAndMergeArrays {
 int [] collections = {1, 44, 8, 2, 41, 90, 100};

 public static int[] sortArray(int[] collections){
    for (int index = 0; index < collections.length; index++){
        int nextElementIndex = 1 + index;
        int currentElement = 0;
        while (nextElementIndex < collections.length) {
            if(collections[index] > collections[nextElementIndex]){
                currentElement = collections[index];
                collections[index] = collections[nextElementIndex];
                collections[nextElementIndex] = currentElement;
            }
            nextElementIndex++;
        }
    }
    return collections;
 }
 
 static int[] MergeAndSortArray (int[] firstArray, int[] secondArray){
    int[] mergedArray =  new int [firstArray.length + secondArray.length];
    int index =0;
    for(int element : firstArray){
        mergedArray[index] = element;
        index++;
    }
    
     for(int element : secondArray){
        mergedArray[index] = element;
        index++;
    }

    return sortArray(mergedArray);

 }

 public static void main(String[] args) {
    int [] firstArray= {2, 3, 1, 4, 6, 5};
    int [] secondArray = {11, 9, 7, 10, 8};

    System.out.println(Arrays.toString(MergeAndSortArray(firstArray, secondArray)));
 }
 
}