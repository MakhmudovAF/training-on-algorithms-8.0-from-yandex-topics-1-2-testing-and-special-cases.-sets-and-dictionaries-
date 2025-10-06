import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        long n = in.nextLong();
        long k = in.nextLong();

        if (k == 0) {
            System.out.println(n);
            return;
        }

        if (n % 10 == 0) {
            System.out.println(n);
            return;
        }

        if (n % 10 == 5) {
            if (k > 0) {
                n += 5;
            }
            System.out.println(n);
            return;
        }

        if ((n % 10) % 2 == 1 && k > 0) {
            n += n % 10;
            k--;
        }

        if (k > 0) {
            long fullCycles = k / 4;
            n += fullCycles * 20;
            k %= 4;

            for (long i = 0; i < k; i++) {
                long last = n % 10;
                if (last == 0) break;
                n += last;
            }
        }

        System.out.println(n);
    }
}