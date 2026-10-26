import java.util.Scanner;

public class Status {

    public static String getStatus(double bmi) {
        if (bmi < 18.5) {
            return "Underweight";
        } else if (bmi < 25) {
            return "Normal";
        } else if (bmi < 30) {
            return "Overweight";
        } else {
            return "Obese";
        }
    }

    public static String[][] calculateBMI(double[][] data) {
        String[][] result = new String[data.length][4];

        for (int i = 0; i < data.length; i++) {
            double weight = data[i][0];
            double heightCm = data[i][1];
            double heightM = heightCm / 100;
            double bmi = weight / (heightM * heightM);

            result[i][0] = String.valueOf(heightCm);
            result[i][1] = String.valueOf(weight);
            result[i][2] = String.valueOf(Math.round(bmi * 100.0) / 100.0);
            result[i][3] = getStatus(bmi);
        }

        return result;
    }

    public static void displayResult(String[][] result) {
        System.out.println("Height(cm)\tWeight(kg)\tBMI\tStatus");

        for (int i = 0; i < result.length; i++) {
            System.out.println(
                result[i][0] + "\t\t" +
                result[i][1] + "\t\t" +
                result[i][2] + "\t" +
                result[i][3]
            );
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double[][] data = new double[10][2];

        for (int i = 0; i < data.length; i++) {
            data[i][0] = input.nextDouble();
            data[i][1] = input.nextDouble();
        }

        String[][] result = calculateBMI(data);

        displayResult(result);

        input.close();
    }
}