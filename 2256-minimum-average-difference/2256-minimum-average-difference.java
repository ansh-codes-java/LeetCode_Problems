class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] pref = new long[n];

        long ans = Long.MAX_VALUE;
        int idx = 0;

        pref[0] = nums[0];

        for(int i = 1; i < n; i++) {
            pref[i] = pref[i-1] + nums[i];
        }

        for(int i = 0; i < n; i++) {

            long first = pref[i] / (i+1);

            long sec = (i != n-1)
                ? (pref[n-1] - pref[i]) / (n-1-i)
                : 0;

            long abs = Math.abs(first-sec);

            if(abs < ans) {
                ans = abs;
                idx = i;
            }
        }

        return idx;
    }
}