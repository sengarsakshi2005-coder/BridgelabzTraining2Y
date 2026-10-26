package Level2b;

import java.util.Scanner;

public class pa {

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

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String text = input.next();

        int userLength = findLength(text);
        int actualLength = text.length();

        System.out.println("Length using charAt(): " + userLength);
        System.out.println("Length using length(): " + actualLength);

        input.close();
    }
}
