import java.util.Scanner;

public class Main1528 {

    public static String restoreString(String s, int[] indices) {
        char[] result = new char[s.length()];

        for (int i = 0; i < s.length(); i++) {
            result[indices[i]] = s.charAt(i);
        }

        return new String(result);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        int n = s.length();
        int[] indices = new int[n];

        for (int i = 0; i < n; i++) {
            indices[i] = sc.nextInt();
        }

        System.out.println(restoreString(s, indices));

        sc.close();
    }
}