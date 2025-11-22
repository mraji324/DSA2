public class pro8
 {
    public static void main(String[] args) {
        String sentence = "Hello World, how are you?";
        
        int count = 0;
        char[] chars = sentence.toCharArray();
        char[] result = new char[chars.length];
        int j = 0; // index for result array
        
        // Loop through each character
        for (int i = 0; i < chars.length; i++) {
            if (chars[i] == ' ') {
                count++; // count spaces
            } else {
                result[j] = chars[i]; // keep non-space characters
                j++;
            }
        }
        
        // Build final string manually
        String noSpaces = "";
        for (int i = 0; i < j; i++) {
            noSpaces += result[i];
        }
        
        System.out.println("Original sentence: " + sentence);
        System.out.println("Number of spaces: " + count);
        System.out.println("Sentence without spaces: " + noSpaces);
    }
}
