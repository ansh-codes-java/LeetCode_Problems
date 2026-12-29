class Solution {
    public boolean isValidDistribution(int[] candies, int mid, long k) {

        long studentCount = 0;

        for (int i = 0; i < candies.length; i++) {

            studentCount += candies[i] / mid;

            if (studentCount >= k) return true;
        }

        return false;
    }

    public int maximumCandies(int[] candies, long k) {

        int max = 0;

        for (int ele : candies) {
            max = Math.max(max, ele);
        }

        int st = 1;
        int end = max;
        int ans = 0;

        while (st <= end) {

            int mid = st + (end - st) / 2;

            if (isValidDistribution(candies, mid, k)) {
                ans = mid;
                st = mid + 1;
            } 
            else {
                end = mid - 1;
            }
        }

        return ans;
    }
}