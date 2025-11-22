public class pro15
 {
    public static void main(String[] args) {
        String str = "Hello Java Programming";

        String result = removeVowels(str);
        System.out.println("Original: " + str);
        System.out.println("Without vowels: " + result);
    }

    public static String removeVowels(String str) {
        String result = "";

        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);

            // Check if character is NOT a vowel
            if (!(c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u' ||
                  c == 'A' || c == 'E' || c == 'I' || c == 'O' || c == 'U')) {
                result += c;  // add only consonants & other chars
            }
        }

        return result;
    }
}
