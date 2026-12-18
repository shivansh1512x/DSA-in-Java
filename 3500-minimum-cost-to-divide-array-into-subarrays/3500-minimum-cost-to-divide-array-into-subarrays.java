class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefNum = new long[n + 1];
        long[] prefCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefNum[i + 1] = prefNum[i] + nums[i];
            prefCost[i + 1] = prefCost[i] + cost[i];
        }

        long totalCost = prefCost[n];
        long[] dp = new long[n + 1];

        for (int i = n - 1; i >= 0; i--) {
            long best = Long.MAX_VALUE;
            long suffixCost = totalCost - prefCost[i];
            for (int j = i + 1; j <= n; j++) {
                long current = prefNum[j] * (prefCost[j] - prefCost[i])
                             + (long) k * suffixCost
                             + dp[j];
                if (current < best) {
                    best = current;
                }
            }
            dp[i] = best;
        }

        return dp[0];
    }
}
