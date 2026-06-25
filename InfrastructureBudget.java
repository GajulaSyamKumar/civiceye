import java.util.Scanner;

public class InfrastructureBudget {
static Scanner sc = new Scanner(System.in);
    public static void run() {

       
        System.out.print("Enter number of repair projects: ");
        int n = sc.nextInt();

        int[] cost = new int[n];
        int[] priority = new int[n];

        for (int i = 0; i < n; i++) {

            System.out.println("\nProject " + (i + 1));

            System.out.print("Repair Cost: ");
            cost[i] = sc.nextInt();

            System.out.print("Priority Value: ");
            priority[i] = sc.nextInt();
        }

        System.out.print("\nEnter Total Budget: ");
        int budget = sc.nextInt();

        int[][] dp = new int[n + 1][budget + 1];

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= budget; j++) {

                if (cost[i - 1] <= j) {

                    dp[i][j] = Math.max(
                            priority[i - 1] + dp[i - 1][j - cost[i - 1]],
                            dp[i - 1][j]
                    );

                } else {

                    dp[i][j] = dp[i - 1][j];
                }
            }
        }

        System.out.println("\nMaximum Priority Achieved = " + dp[n][budget]);
    }
}