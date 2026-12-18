class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefNums = new long[n + 1];
        long[] prefCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefNums[i + 1] = prefNums[i] + nums[i];
            prefCost[i + 1] = prefCost[i] + cost[i];
        }

        long totalCost = prefCost[n];
        long[] dp = new long[n + 1];
        Arrays.fill(dp, Long.MAX_VALUE);
        dp[0] = 0L;

        for (int i = 1; i <= n; i++) {
            long s = prefNums[i];
            long c = prefCost[i];
            for (int j = 0; j < i; j++) {
                long subCost = s * (c - prefCost[j]) + (long) k * (totalCost - prefCost[j]);
                if (dp[j] + subCost < dp[i]) {
                    dp[i] = dp[j] + subCost;
                }
            }
        }

        return dp[n];
    }
}