
public class StringsToUpperCase{
    public static String ConvertToUpperCase(String word){
        String UpperCaseWords = "";
        for (int index = 0; index < word.length(); index++){
            char character = word.charAt(index);
            if(character >= 'a' && character <= 'z'){
                character -=32;
                UpperCaseWords+= character;
            }else{
                UpperCaseWords+= character;
            }
        }
        return UpperCaseWords;
    }

    public static void main (String[] args){
        String result = ConvertToUpperCase("hEllo1R");
        System.out.println(result);
    }
}