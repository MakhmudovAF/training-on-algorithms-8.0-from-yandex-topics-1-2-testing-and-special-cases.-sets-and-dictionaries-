import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt(), b = scanner.nextInt(), c = scanner.nextInt();
        int v0 = scanner.nextInt(), v1 = scanner.nextInt(), v2 = scanner.nextInt();

        double dv0 = 1.0 / v0, dv1 = 1.0 / v1, dv2 = 1.0 / v2;

        double[] strategies = {
                a*dv0 + c*dv1 + b*dv2,
                b*dv0 + c*dv1 + a*dv2,

                (a + b) * (dv0 + dv1),

                a*dv0 + c*(dv0 + dv1) + a*dv2,
                b*dv0 + c*(dv0 + dv1) + b*dv2,

                a*(2*dv0 + dv1) + c*dv0 + b*dv1,
                b*(2*dv0 + dv1) + c*dv0 + a*dv1,

                a*(3*dv0 + 2*dv1) + c*(dv0 + dv1),
                b*(3*dv0 + 2*dv1) + c*(dv0 + dv1)
        };

        double minTime = strategies[0];
        for (double time : strategies) {
            minTime = Math.min(minTime, time);
        }

        System.out.printf("%.15f\n", minTime);
    }
}