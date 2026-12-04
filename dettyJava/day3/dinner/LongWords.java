public class LongWords {

    public static int countLongWords(String sentence) {
        int count = 0;
        int letterCount = 0;
        for (int index = 0; index < sentence.length(); index++) {
            if (sentence.charAt(index) == ' ') {
                if (letterCount > 5) {
                    count = count + 1;
                }
                letterCount = 0;
            } else {
                letterCount = letterCount + 1;
            }
        }
        if (letterCount > 5) {
            count = count + 1;
        }
        return count;
    }

    public static void main(String[] args) {
        String sentence = "I love programming because it is wonderful";
        System.out.println(countLongWords(sentence));
    }
}