import java.util.Scanner;

public class linearsearch2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        sc.nextLine();

        String[] sentences = new String[n];

        for (int i = 0; i < n; i++) {
            sentences[i] = sc.nextLine();
        }

        String word = sc.nextLine();
        String result = "Not Found";

        for (String sentence : sentences) {
            if (sentence.contains(word)) {
                result = sentence;
                break;
            }
        }

        System.out.println(result);

        sc.close();
    }
}