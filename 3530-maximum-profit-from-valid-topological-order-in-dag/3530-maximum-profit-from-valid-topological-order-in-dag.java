import java.util.Arrays;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        // pred[v] contains all direct predecessors of node v.
        int[] pred = new int[n];
        for (int[] edge : edges) {
            int u = edge[0], v = edge[1];
            pred[v] |= 1 << u;
        }

        int totalMasks = 1 << n;
        int fullMask = totalMasks - 1;

        // dp[mask] = maximum profit after processing exactly the nodes in mask.
        int[] dp = new int[totalMasks];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < totalMasks; mask++) {
            if (dp[mask] < 0) continue;

            int position = Integer.bitCount(mask) + 1;
            int remaining = fullMask ^ mask;

            while (remaining != 0) {
                int bit = remaining & -remaining;
                int v = Integer.numberOfTrailingZeros(bit);
                remaining -= bit;

                // v can be processed only after all its predecessors.
                if ((pred[v] & mask) == pred[v]) {
                    int nextMask = mask | bit;
                    int profit = dp[mask] + score[v] * position;
                    if (profit > dp[nextMask]) {
                        dp[nextMask] = profit;
                    }
                }
            }
        }

        return dp[fullMask];
    }
}