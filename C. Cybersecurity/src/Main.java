import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String s = scanner.next();
        int n = s.length();

        int[] freq = new int[26];
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        long totalPairs = (long) n * (n - 1) / 2;
        long samePairs = 0;

        for (int count : freq) {
            if (count > 1) {
                samePairs += (long) count * (count - 1) / 2;
            }
        }

        long result = totalPairs - samePairs + 1;
        System.out.println(result);
    }
}