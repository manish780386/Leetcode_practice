import java.util.Scanner;

public class Main1374 {

    public static String generateTheString(int n) {
        StringBuilder sb = new StringBuilder();

        if (n % 2 == 1) {
            for (int i = 0; i < n; i++) {
                sb.append('a');
            }
        } else {
            for (int i = 0; i < n - 1; i++) {
                sb.append('a');
            }

            sb.append('b');
        }

        return sb.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        System.out.println(generateTheString(n));

        sc.close();
    }
}