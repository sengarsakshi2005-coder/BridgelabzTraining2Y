import java.util.Scanner;

public class p10 {

    public static String convertToLowerCase(String text) {
        String result = "";

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (ch >= 'A' && ch <= 'Z') {
                ch = (char)(ch + 32);
            }

            result += ch;
        }

        return result;
    }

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

        String text = input.nextLine();

        String result1 = convertToLowerCase(text);
        String result2 = text.toLowerCase();

        System.out.println("Using charAt(): " + result1);
        System.out.println("Using toLowerCase(): " + result2);
        System.out.println("Both results are same: " + compareStrings(result1, result2));

        input.close();
    }
}