public class pro9
 {

    public static void main(String[] args) {

        String sentence = "I need code for maximum word in the sentence in Java";

        String longestWord = "";
        String currentWord = "";

        for (int i = 0; i < sentence.length(); i++) {
            char c = sentence.charAt(i);

            // If the character is not a space, build the current word
            if (c != ' ') {
                currentWord += c;
            } else {
                // A space means a word ended → compare lengths
                if (currentWord.length() > longestWord.length()) {
                    longestWord = currentWord;
                }
                currentWord = ""; // reset for next word
            }
        }

        // After the loop, compare last word (since it may not end with space)
        if (currentWord.length() > longestWord.length()) {
            longestWord = currentWord;
        }

        System.out.println("Longest word: " + longestWord);
    }
}
