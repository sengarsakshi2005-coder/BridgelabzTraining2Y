import java.util.Scanner;

public class pseven {

    public static int[] findTrimPositions(String text) {
        int start = 0;
        int end = text.length() - 1;

        while (start <= end && text.charAt(start) == ' ') {
            start++;
        }

        while (end >= start && text.charAt(end) == ' ') {
            end--;
        }

        return new int[]{start, end + 1};
    }

    public static String createSubstring(String text, int start, int end) {
        String result = "";

        for (int i = start; i < end; i++) {
            result += text.charAt(i);
        }

        return result;
    }

    public static boolean compareStrings(String first, String second) {
        if (first.length() != second.length()) {
            return false;
        }

        for (int i = 0; i < first.length(); i++) {
            if (first.charAt(i) != second.charAt(i)) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String text = input.nextLine();

        int[] positions = findTrimPositions(text);

        String result1 = createSubstring(text, positions[0], positions[1]);
        String result2 = text.trim();

        System.out.println("Using charAt(): " + result1);
        System.out.println("Using trim(): " + result2);
        System.out.println("Both results are same: " + compareStrings(result1, result2));

        input.close();
    }
}