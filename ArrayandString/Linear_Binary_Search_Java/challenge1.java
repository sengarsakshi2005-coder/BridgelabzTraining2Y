import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.InputStreamReader;
import java.util.Scanner;

public class challenge1 {
    public static void main(String[] args) throws Exception {
        StringBuilder builder = new StringBuilder();
        StringBuffer buffer = new StringBuffer();

        long start1 = System.nanoTime();

        for (int i = 0; i < 1000000; i++) {
            builder.append("hello");
        }

        long end1 = System.nanoTime();

        long start2 = System.nanoTime();

        for (int i = 0; i < 1000000; i++) {
            buffer.append("hello");
        }

        long end2 = System.nanoTime();

        Scanner sc = new Scanner(System.in);
        String fileName = sc.nextLine();

        long start3 = System.nanoTime();
        int fileReaderWords = 0;

        BufferedReader br1 = new BufferedReader(new FileReader(fileName));
        String line;

        while ((line = br1.readLine()) != null) {
            if (!line.trim().isEmpty()) {
                fileReaderWords += line.trim().split("\\s+").length;
            }
        }

        br1.close();
        long end3 = System.nanoTime();

        long start4 = System.nanoTime();
        int inputStreamReaderWords = 0;

        BufferedReader br2 = new BufferedReader(
            new InputStreamReader(new FileInputStream(fileName), "UTF-8")
        );

        while ((line = br2.readLine()) != null) {
            if (!line.trim().isEmpty()) {
                inputStreamReaderWords += line.trim().split("\\s+").length;
            }
        }

        br2.close();
        long end4 = System.nanoTime();

        System.out.println("StringBuilder: " + (end1 - start1) + " ns");
        System.out.println("StringBuffer: " + (end2 - start2) + " ns");
        System.out.println("FileReader words: " + fileReaderWords);
        System.out.println("FileReader time: " + (end3 - start3) + " ns");
        System.out.println("InputStreamReader words: " + inputStreamReaderWords);
        System.out.println("InputStreamReader time: " + (end4 - start4) + " ns");

        sc.close();
    }
}