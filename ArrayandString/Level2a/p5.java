import java.util.Scanner;

public class p5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int number = input.nextInt();

        if (number < 0) {
            System.out.println("Invalid Number.");
            System.exit(0);
        }

        int count = 0;
        int temp = number;

        if (temp == 0) {
            count = 1;
        } else {
            while (temp != 0) {
                count++;
                temp /= 10;
            }
        }

        int[] digits = new int[count];

        for (int i = 0; i < digits.length; i++) {
            digits[i] = number % 10;
            number /= 10;
        }

        int[] reverse = new int[count];

        for (int i = 0; i < digits.length; i++) {
            reverse[i] = digits[count - 1 - i];
        }

        System.out.print("Reversed Number: ");

        for (int i = reverse.length - 1; i >= 0; i--) {
            System.out.print(reverse[i]);
        }

        input.close();
    }
}