import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int m = scanner.nextInt();
        scanner.nextLine();

        char[][] grid = new char[n][m];
        for (int i = 0; i < n; i++) {
            grid[i] = scanner.nextLine().toCharArray();
        }

        int result = Integer.MIN_VALUE;

        for (int maxRow = 0; maxRow < n; maxRow++) {
            for (int minCol = 0; minCol < m; minCol++) {

                int rowSum = 0;
                for (int j = 0; j < m; j++) {
                    if (grid[maxRow][j] == '+') rowSum++;
                    else if (grid[maxRow][j] == '-') rowSum--;
                    else rowSum++; // '?' → '+'
                }

                int colSum = 0;
                for (int i = 0; i < n; i++) {
                    if (grid[i][minCol] == '+') colSum++;
                    else if (grid[i][minCol] == '-') colSum--;
                    else colSum--;
                }

                if (grid[maxRow][minCol] == '?') {
                    int option1 = rowSum - (colSum + 2);
                    int option2 = (rowSum - 2) - colSum;
                    result = Math.max(result, Math.max(option1, option2));
                } else {
                    result = Math.max(result, rowSum - colSum);
                }
            }
        }

        System.out.println(result);
    }
}