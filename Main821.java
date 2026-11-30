import java.util.Scanner;
import java.util.Arrays;

public class Main821 {

    public static int[] shortestToChar(String s, char c) {
        int n = s.length();
        int[] result = new int[n];

        int prev = -n;

        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == c) {
                prev = i;
            }

            result[i] = i - prev;
        }

        prev = 2 * n;

        for (int i = n - 1; i >= 0; i--) {
            if (s.charAt(i) == c) {
                prev = i;
            }

            result[i] = Math.min(result[i], prev - i);
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String s = sc.nextLine();

        System.out.print("Enter character: ");
        char c = sc.next().charAt(0);

        int[] result = shortestToChar(s, c);

        System.out.println("Shortest Distances: " + Arrays.toString(result));

        sc.close();
    }
}