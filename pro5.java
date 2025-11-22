public class pro5{
    public static void main(String[] args) {
        String str = "programming";

        System.out.println("Repeated characters:");
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            int count = 0;
            for (int j = i + 1; j < str.length(); j++) {
                if (ch == str.charAt(j)) {
                    count++;
                }
            }
            if (count > 0) {
                System.out.println(ch);
            }
        }
    }
}

