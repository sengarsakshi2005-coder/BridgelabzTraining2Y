import java.util.Scanner;

public class p2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] names = {"Amar", "Akbar", "Anthony"};
        double[] ages = new double[3];
        double[] heights = new double[3];

        for (int i = 0; i < ages.length; i++) {
            System.out.print("Enter age of " + names[i] + ": ");
            ages[i] = input.nextDouble();

            System.out.print("Enter height of " + names[i] + ": ");
            heights[i] = input.nextDouble();
        }

        int youngest = 0;
        int tallest = 0;

        for (int i = 1; i < ages.length; i++) {
            if (ages[i] < ages[youngest]) {
                youngest = i;
            }

            if (heights[i] > heights[tallest]) {
                tallest = i;
            }
        }

        System.out.println("Youngest = " + names[youngest]);
        System.out.println("Tallest = " + names[tallest]);

        input.close();
    }
}