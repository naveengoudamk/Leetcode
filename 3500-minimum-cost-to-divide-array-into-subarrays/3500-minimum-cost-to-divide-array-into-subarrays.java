class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefixNums = new long[n + 1];
        long[] prefixCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefixNums[i + 1] = prefixNums[i] + nums[i];
            prefixCost[i + 1] = prefixCost[i] + cost[i];
        }

        long[] dp = new long[n + 1];
        java.util.Arrays.fill(dp, Long.MAX_VALUE);
        dp[n] = 0;

        for (int l = n - 1; l >= 0; l--) {
            long suffixCostSum = prefixCost[n] - prefixCost[l];
            for (int r = l; r < n; r++) {
                long subCostSum = prefixCost[r + 1] - prefixCost[l];
                long currentCost = prefixNums[r + 1] * subCostSum + (long) k * suffixCostSum;
                dp[l] = Math.min(dp[l], currentCost + dp[r + 1]);
            }
        }

        return dp[0];
    }
}
