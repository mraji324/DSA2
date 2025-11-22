public class pro13 {
    public static void main(String[] args) {
        String sentence = "java code java program code example";

        String[] words = sentence.split(" ");
        System.out.println("Duplicate words:");

        for (int i = 0; i < words.length; i++) {
            int count = 1;
            if (words[i].equals("0")) continue;

            for (int j = i + 1; j < words.length; j++) {
                if (words[i].equals(words[j])) {
                    count++;
                    words[j] = "0"; // mark as counted
                }
            }

            if (count > 1) {
                System.out.println(words[i] + " occurs " + count + " times");
            }
        }
    }
}
