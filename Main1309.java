import java.util.Scanner;

public class Main1309{

    public static String freqAlphabets(String s) {
        StringBuilder result = new StringBuilder();

        int i = 0;

        while (i < s.length()) {
            if (i + 2 < s.length() && s.charAt(i + 2) == '#') {
                int num = Integer.parseInt(s.substring(i, i + 2));

                result.append((char) ('a' + num - 1));

                i += 3;
            } else {
                int num = s.charAt(i) - '0';

                result.append((char) ('a' + num - 1));

                i++;
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        System.out.println(freqAlphabets(s));

        sc.close();
    }
}