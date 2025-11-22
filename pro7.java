public class pro7 {
    public static void main(String[] args) {
        String sentence = "Java is a powerful programming language";

        int wordCount = 0;
        boolean inWord = false;
        for (int i = 0; i < sentence.length(); i++) {
            char ch = sentence.charAt(i);
            if (ch == ' ') {
                if (inWord) {
                    wordCount++;
                    inWord = false;
                }
            } else {
                inWord = true;
            }
        }
        if (inWord) {
            wordCount++;
        }
        System.out.println("Sentence: " + sentence);
        System.out.println("Number of words: " + wordCount);
    }
}
