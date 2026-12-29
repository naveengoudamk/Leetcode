import java.util.Arrays;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] pre = new int[n];
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            pre[v] |= (1 << u);
        }

        int totalMasks = 1 << n;
        int[] dp = new int[totalMasks];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < totalMasks; mask++) {
            if (dp[mask] == -1) continue;

            int pos = Integer.bitCount(mask) + 1;

            for (int v = 0; v < n; v++) {
                if ((mask & (1 << v)) == 0 && (mask & pre[v]) == pre[v]) {
                    int nextMask = mask | (1 << v);
                    dp[nextMask] = Math.max(dp[nextMask], dp[mask] + pos * score[v]);
                }
            }
        }

        return dp[totalMasks - 1];
    }
}
