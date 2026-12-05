import java.util.Scanner;

public class Main1047 {

    public static String removeDuplicates(String s) {
        StringBuilder sb = new StringBuilder();

        for (char ch : s.toCharArray()) {
            int n = sb.length();

            if (n > 0 && sb.charAt(n - 1) == ch) {
                sb.deleteCharAt(n - 1);
            } else {
                sb.append(ch);
            }
        }

        return sb.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        System.out.println(removeDuplicates(s));

        sc.close();
    }
}