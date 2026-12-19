import java.util.Scanner;

public class Main1961 {

    public static boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();

        for (String word : words) {
            sb.append(word);

            if (sb.length() == s.length()) {
                return sb.toString().equals(s);
            }

            if (sb.length() > s.length()) {
                return false;
            }
        }

        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        int n = sc.nextInt();
        sc.nextLine();

        String[] words = new String[n];

        for (int i = 0; i < n; i++) {
            words[i] = sc.next();
        }

        System.out.println(isPrefixString(s, words));

        sc.close();
    }
}