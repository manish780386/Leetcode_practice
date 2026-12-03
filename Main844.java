import java.util.Scanner;

public class Main844 {

    public static boolean backspaceCompare(String s, String t) {
        return process(s).equals(process(t));
    }

    public static String process(String str) {
        StringBuilder sb = new StringBuilder();

        for (char ch : str.toCharArray()) {
            if (ch == '#') {
                if (sb.length() > 0) {
                    sb.deleteCharAt(sb.length() - 1);
                }
            } else {
                sb.append(ch);
            }
        }

        return sb.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();
        String t = sc.nextLine();

        System.out.println(backspaceCompare(s, t));

        sc.close();
    }
}