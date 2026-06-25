package travelflow;

import java.util.*;

public class GreedyDPUtils {
    public static void activitySelection(int[] start, int[] finish) {
        int n = start.length;
        Integer[] index = new Integer[n];

        for (int i = 0; i < n; i++)
            index[i] = i;

        Arrays.sort(index, Comparator.comparingInt(i -> finish[i]));

        System.out.println("Selected transport schedules:");

        int lastFinish = -1;

        for (int i : index) {
            if (start[i] >= lastFinish) {
                System.out.println("Start: " + start[i] + " Finish: " + finish[i]);
                lastFinish = finish[i];
            }
        }
    }

    public static double fractionalKnapsack(int[] weight, int[] profit, int capacity) {
        int n = weight.length;

        Integer[] index = new Integer[n];

        for (int i = 0; i < n; i++)
            index[i] = i;

        Arrays.sort(index, (a, b) ->
                Double.compare((double) profit[b] / weight[b], (double) profit[a] / weight[a])
        );

        double total = 0;

        for (int i : index) {
            if (capacity >= weight[i]) {
                total += profit[i];
                capacity -= weight[i];
            } else {
                total += ((double) profit[i] / weight[i]) * capacity;
                break;
            }
        }

        return total;
    }

    public static int zeroOneKnapsack(int[] weight, int[] profit, int capacity) {
        int n = weight.length;
        int[][] dp = new int[n + 1][capacity + 1];

        for (int i = 1; i <= n; i++) {
            for (int c = 1; c <= capacity; c++) {
                if (weight[i - 1] <= c) {
                    dp[i][c] = Math.max(
                            profit[i - 1] + dp[i - 1][c - weight[i - 1]],
                            dp[i - 1][c]
                    );
                } else {
                    dp[i][c] = dp[i - 1][c];
                }
            }
        }

        return dp[n][capacity];
    }

    public static int editDistance(String a, String b) {
        int m = a.length();
        int n = b.length();

        int[][] dp = new int[m + 1][n + 1];

        for (int i = 0; i <= m; i++)
            dp[i][0] = i;

        for (int j = 0; j <= n; j++)
            dp[0][j] = j;

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (a.charAt(i - 1) == b.charAt(j - 1))
                    dp[i][j] = dp[i - 1][j - 1];
                else
                    dp[i][j] = 1 + Math.min(
                            dp[i - 1][j - 1],
                            Math.min(dp[i - 1][j], dp[i][j - 1])
                    );
            }
        }

        return dp[m][n];
    }
}