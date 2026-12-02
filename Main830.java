import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class Main830 {

    public static List<List<Integer>> largeGroupPositions(String s) {
        List<List<Integer>> result = new ArrayList<>();

        int i = 0;
        int n = s.length();

        while (i < n) {
            int j = i;

            while (j < n && s.charAt(j) == s.charAt(i)) {
                j++;
            }

            if (j - i >= 3) {
                List<Integer> group = new ArrayList<>();

                group.add(i);
                group.add(j - 1);

                result.add(group);
            }

            i = j;
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String s = sc.nextLine();

        List<List<Integer>> result = largeGroupPositions(s);

        System.out.println("Large Group Positions: " + result);

        sc.close();
    }
}