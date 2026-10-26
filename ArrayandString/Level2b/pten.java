public class pten {

    public static int[][] generateScores(int number) {
        int[][] scores = new int[number][3];

        for (int i = 0; i < scores.length; i++) {
            for (int j = 0; j < scores[i].length; j++) {
                scores[i][j] = 10 + (int)(Math.random() * 90);
            }
        }

        return scores;
    }

    public static double[][] calculateResults(int[][] scores) {
        double[][] results = new double[scores.length][3];

        for (int i = 0; i < scores.length; i++) {
            double total = scores[i][0] + scores[i][1] + scores[i][2];
            double average = total / 3;
            double percentage = (total / 300) * 100;

            results[i][0] = Math.round(total * 100.0) / 100.0;
            results[i][1] = Math.round(average * 100.0) / 100.0;
            results[i][2] = Math.round(percentage * 100.0) / 100.0;
        }

        return results;
    }

    public static String[][] calculateGrades(double[][] results) {
        String[][] grades = new String[results.length][1];

        for (int i = 0; i < results.length; i++) {
            double percentage = results[i][2];

            if (percentage >= 80) {
                grades[i][0] = "A";
            } else if (percentage >= 70) {
                grades[i][0] = "B";
            } else if (percentage >= 60) {
                grades[i][0] = "C";
            } else if (percentage >= 50) {
                grades[i][0] = "D";
            } else if (percentage >= 40) {
                grades[i][0] = "E";
            } else {
                grades[i][0] = "R";
            }
        }

        return grades;
    }

    public static void displayScorecard(
            int[][] scores,
            double[][] results,
            String[][] grades) {

        System.out.println(
            "Student\tPhysics\tChemistry\tMaths\tTotal\tAverage\tPercentage\tGrade"
        );

        for (int i = 0; i < scores.length; i++) {
            System.out.println(
                (i + 1) + "\t" +
                scores[i][0] + "\t" +
                scores[i][1] + "\t\t" +
                scores[i][2] + "\t" +
                results[i][0] + "\t" +
                results[i][1] + "\t" +
                results[i][2] + "\t\t" +
                grades[i][0]
            );
        }
    }

    public static void main(String[] args) {
        int numberOfStudents = 10;

        int[][] scores = generateScores(numberOfStudents);
        double[][] results = calculateResults(scores);
        String[][] grades = calculateGrades(results);

        displayScorecard(scores, results, grades);
    }
}