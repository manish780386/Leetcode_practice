import java.util.Scanner;

public class Main1370 {

    public static String sortString(String s) {
        int[] freq = new int[26];

        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        StringBuilder result = new StringBuilder();

        while (result.length() < s.length()) {

            for (int i = 0; i < 26; i++) {
                if (freq[i] > 0) {
                    result.append((char) ('a' + i));
                    freq[i]--;
                }
            }

            for (int i = 25; i >= 0; i--) {
                if (freq[i] > 0) {
                    result.append((char) ('a' + i));
                    freq[i]--;
                }
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        System.out.println(sortString(s));

        sc.close();
    }
}