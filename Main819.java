import java.util.Scanner;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Main819 {

    public static String mostCommonWord(String paragraph, String[] banned) {
        Set<String> bannedSet = new HashSet<>();

        for (String word : banned) {
            bannedSet.add(word.toLowerCase());
        }

        Map<String, Integer> map = new HashMap<>();

        String[] words = paragraph.toLowerCase().split("[^a-z]+");

        String result = "";
        int max = 0;

        for (String word : words) {
            if (!bannedSet.contains(word)) {
                int count = map.getOrDefault(word, 0) + 1;
                map.put(word, count);

                if (count > max) {
                    max = count;
                    result = word;
                }
            }
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter paragraph: ");
        String paragraph = sc.nextLine();

        System.out.print("Enter number of banned words: ");
        int n = sc.nextInt();

        String[] banned = new String[n];

        System.out.println("Enter banned words:");

        for (int i = 0; i < n; i++) {
            banned[i] = sc.next();
        }

        String result = mostCommonWord(paragraph, banned);

        System.out.println("Most Common Word: " + result);

        sc.close();
    }
}