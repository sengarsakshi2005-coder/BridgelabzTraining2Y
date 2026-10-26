import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Scanner;

public class filereader2 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        String fileName = sc.nextLine();
        String target = sc.nextLine();

        BufferedReader br = new BufferedReader(new FileReader(fileName));
        int count = 0;
        String line;

        while ((line = br.readLine()) != null) {
            String[] words = line.split("\\s+");

            for (String word : words) {
                if (word.equals(target)) {
                    count++;
                }
            }
        }

        br.close();

        System.out.println(count);

        sc.close();
    }
}