import java.util.*;

public class pro3 {
    public static void main(String[] args) {

        int[] a = {1,2,3,4,5,6,7};
        int n = a.length;

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter target: ");
        int k = sc.nextInt();

        int[] b = new int[n];
        int index = 0;
        for (int i = n - 1; i >= n - k; i--) {
            b[index++] = a[i];
        }
        for (int i = 0; i < n - k; i++) {
            b[index++] = a[i];
        }
        for (int x : b) {
            System.out.print(x);
        }
    }
}
