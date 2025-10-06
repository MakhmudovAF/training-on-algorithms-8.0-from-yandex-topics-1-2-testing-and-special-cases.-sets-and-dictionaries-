import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        scanner.nextLine();

        String[] input = scanner.nextLine().split(" ");
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = Integer.parseInt(input[i]);
        }

        int[] vasya = new int[(n + 1) / 2];
        int[] masha = new int[n / 2];

        for (int i = 0; i < n; i++) {
            if (i % 2 == 0) {
                vasya[i / 2] = a[i];
            } else {
                masha[i / 2] = a[i];
            }
        }

        Arrays.sort(vasya);
        Arrays.sort(masha);

        int sumVasya = 0;
        int sumMasha = 0;
        for (int num : vasya) sumVasya += num;
        for (int num : masha) sumMasha += num;
        int originalJoy = sumVasya - sumMasha;

        if (vasya.length > 0 && masha.length > 0 && vasya[0] < masha[masha.length - 1]) {
            int newJoy = originalJoy + 2 * (masha[masha.length - 1] - vasya[0]);
            System.out.println(Math.max(originalJoy, newJoy));
        } else {
            System.out.println(originalJoy);
        }
    }
}