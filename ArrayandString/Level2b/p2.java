import java.util.Scanner;

public class p2 {

    public static int findLength(String text) {
        int count = 0;

        try {
            while (true) {
                text.charAt(count);
                count++;
            }
        } catch (StringIndexOutOfBoundsException e) {
            return count;
        }
    }

    public static String[] splitText(String text) {
        int length = findLength(text);
        int wordCount = 1;

        for (int i = 0; i < length; i++) {
            if (text.charAt(i) == ' ') {
                wordCount++;
            }
        }

        String[] words = new String[wordCount];
        int wordIndex = 0;
        int start = 0;

        for (int i = 0; i <= length; i++) {
            if (i == length || text.charAt(i) == ' ') {
                String word = "";

                for (int j = start; j < i; j++) {
                    word += text.charAt(j);
                }

                words[wordIndex] = word;
                wordIndex++;
                start = i + 1;
            }
        }

        return words;
    }

    public static boolean compareArrays(String[] first, String[] second) {
        if (first.length != second.length) {
            return false;
        }

        for (int i = 0; i < first.length; i++) {
            if (!first[i].equals(second[i])) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String text = input.nextLine();

        String[] result1 = splitText(text);
        String[] result2 = text.split(" ");

        System.out.println("User Defined Split:");

        for (int i = 0; i < result1.length; i++) {
            System.out.println(result1[i]);
        }

        System.out.println("Built-in Split:");

        for (int i = 0; i < result2.length; i++) {
            System.out.println(result2[i]);
        }

        System.out.println("Both results are same: " + compareArrays(result1, result2));

        input.close();
    }
}
