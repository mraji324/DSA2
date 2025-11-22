public class pro10 {

    // Function to check if a number is happy
    public static boolean isHappy(int n) {
        int slow = n;
        int fast = n;

        // Use Floyd's cycle detection algorithm
        do {
            slow = sumOfSquares(slow);               // move one step
            fast = sumOfSquares(sumOfSquares(fast)); // move two steps
        } while (slow != fast);

        return slow == 1;
    }

    // Function to calculate sum of squares of digits (no built-in functions)
    private static int sumOfSquares(int num) {
        int sum = 0;
        while (num > 0) {
            int digit = num % 10;   // extract last digit
            sum = sum + (digit * digit); // square manually
            num = num / 10;         // remove last digit
        }
        return sum;
    }

    // Driver code
    public static void main(String[] args) {
        int number = 19; // Example input
        if (isHappy(number)) {
            System.out.println(number + " is a Happy Number!");
        } else {
            System.out.println(number + " is NOT a Happy Number.");
        }
    }
}
