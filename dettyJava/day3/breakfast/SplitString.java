

public class SplitString {

    public static String[] splitString(String text) {
        int count = 0;
        String word = "";
        for (int index = 0; index < text.length(); index++) {
            if (text.charAt(index) == ' ') {
                if (!word.equals("")) {
                    count = count + 1;
                    word = "";
                }
            } else {
                word = word + text.charAt(index);
            }
        }
        if (!word.equals("")) {
            count = count + 1;
        }

        String[] words = new String[count];
        int position = 0;
        word = "";
        for (int index = 0; index < text.length(); index++) {
            if (text.charAt(index) == ' ') {
                if (!word.equals("")) {
                    words[position] = word;
                    position = position + 1;
                    word = "";
                }
            } else {
                word = word + text.charAt(index);
            }
        }
        if (!word.equals("")) {
            words[position] = word;
        }
        return words;
    }

    public static void main(String[] args) {
        String sentence = "I love programming";
        String[] result = splitString(sentence);
        for (int index = 0; index < result.length; index++) {
            System.out.println(result[index]);
        }
    }
}