import java.util.Scanner;

public class Anagram8 {

    public static boolean areAnagrams(String first, String second) {
        if (first.length() != second.length()) {
            return false;
        }

        int[] frequencyFirst = new int[256];
        int[] frequencySecond = new int[256];

        for (int i = 0; i < first.length(); i++) {
            frequencyFirst[first.charAt(i)]++;
            frequencySecond[second.charAt(i)]++;
        }

        for (int i = 0; i < 256; i++) {
            if (frequencyFirst[i] != frequencySecond[i]) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String first = input.nextLine();
        String second = input.nextLine();

        if (areAnagrams(first, second)) {
            System.out.println("Anagrams");
        } else {
            System.out.println("Not Anagrams");
        }

        input.close();
    }
}