import java.util.HashSet;
import java.util.Scanner;

public class stringbuilder2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();
        StringBuilder result = new StringBuilder();
        HashSet<Character> set = new HashSet<>();

        for (char c : s.toCharArray()) {
            if (set.add(c)) {
                result.append(c);
            }
        }

        System.out.println(result);

        sc.close();
    }
}