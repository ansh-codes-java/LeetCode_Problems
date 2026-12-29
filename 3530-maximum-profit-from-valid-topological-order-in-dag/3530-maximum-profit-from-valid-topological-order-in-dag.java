class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        // prereqMask[v] stores all nodes u that must appear before v.
        int[] prereqMask = new int[n];
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            prereqMask[v] |= (1 << u);
        }

        int totalMasks = 1 << n;
        int[] dp = new int[totalMasks];
        Arrays.fill(dp, Integer.MIN_VALUE);
        dp[0] = 0;

        for (int mask = 0; mask < totalMasks; mask++) {
            if (dp[mask] == Integer.MIN_VALUE) {
                continue;
            }

            int pos = Integer.bitCount(mask) + 1; // Next 1-based position

            for (int v = 0; v < n; v++) {
                boolean alreadyTaken = (mask & (1 << v)) != 0;
                boolean prereqsDone = (mask & prereqMask[v]) == prereqMask[v];

                if (!alreadyTaken && prereqsDone) {
                    int nextMask = mask | (1 << v);
                    int candidate = dp[mask] + score[v] * pos;
                    if (candidate > dp[nextMask]) {
                        dp[nextMask] = candidate;
                    }
                }
            }
        }

        return dp[totalMasks - 1];
    }
}