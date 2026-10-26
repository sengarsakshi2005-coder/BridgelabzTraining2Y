import java.util.Scanner;

public class p1 {

    public static boolean compareStrings(String text1, String text2) {
        if (text1.length() != text2.length()) {
            return false;
        }

        for (int i = 0; i < text1.length(); i++) {
            if (text1.charAt(i) != text2.charAt(i)) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String text1 = input.next();
        String text2 = input.next();

        boolean result1 = compareStrings(text1, text2);
        boolean result2 = text1.equals(text2);

        System.out.println("Using charAt(): " + result1);
        System.out.println("Using equals(): " + result2);
        System.out.println("Both results are same: " + (result1 == result2));

        input.close();
    }
}