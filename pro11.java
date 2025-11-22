public class pro11 {
    public static void main(String[] args) {
        String sentence = "I need code for maximum word in the sentence in Java";

        String longest = findLongestWord(sentence);
        System.out.println("Longest word: " + longest);
    }

    public static String findLongestWord(String sentence) {
        if (sentence == null || sentence.isEmpty()) return "";

        String[] words = sentence.split("\\s+");  // split by spaces
        String longest = "";

        // for-each loop
        for (String word : words) {
            word = word.replaceAll("[^a-zA-Z0-9]", "");  // clean punctuation

            if (word.length() > longest.length()) {
                longest = word;
            }
        }

        return longest;
    }
}
