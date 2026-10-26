import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.Scanner;

public class inputstreamreader1 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        String fileName = sc.nextLine();

        BufferedReader br = new BufferedReader(
            new InputStreamReader(new FileInputStream(fileName), "UTF-8")
        );

        String line;

        while ((line = br.readLine()) != null) {
            System.out.println(line);
        }

        br.close();
        sc.close();
    }
}