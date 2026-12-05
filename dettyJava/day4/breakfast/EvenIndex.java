
public class EvenIndex {

    static void printEvenIndex(String sentence){
        for (int index = 0; index < sentence.length(); index+=2){
            char Even = sentence.charAt(index);
            System.out.println(Even);
        }
    }
 public static void main(String[] args){
    printEvenIndex("Semicolon");
 }
}

