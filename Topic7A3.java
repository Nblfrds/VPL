import java.util.Scanner;

public class Topic7A3 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int R = scan.nextInt();
        int C = scan.nextInt();

        int[][] map = new int[R][C];

        for (int i = 0; i < R; i++) {
            for (int j = 0; j < C; j++) {
                map[i][j] = scan.nextInt();
            }
        }
        scan.close();

        int maxValue = -1;
        int bestR = 0;
        int bestC = 0;

        for (int i = 0; i < R; i++) {
            for (int j = 0; j < C; j++) {
                if (map[i][j] == -1) {
                    continue;
                }
                int total = map[i][j];

                for (int n = i + 1; n < R; n++) {
                    if (map[n][j] == -1) {
                        break;
                    }
                    total += map[n][j];
                }

                for (int n = i - 1; n >= 0; n--) {
                    if (map[n][j] == -1) {
                        break;
                    }
                    total += map[n][j];
                }

                for (int n = j + 1; n < C; n++) {
                    if (map[i][n] == -1) {
                        break;
                    }
                    total += map[i][n];
                }

                for (int n = j - 1; n >= 0; n--) {
                    if (map[i][n] == -1) {
                        break;
                    }
                    total += map[i][n];
                }

                if (total > maxValue) {
                    maxValue = total;
                    bestR = i;
                    bestC = j;
                }
            }
        }

        System.out.println("Best Position: (" + bestR + ", " + bestC + ")");
        System.out.println("Total Value: " + maxValue);
    }
}
