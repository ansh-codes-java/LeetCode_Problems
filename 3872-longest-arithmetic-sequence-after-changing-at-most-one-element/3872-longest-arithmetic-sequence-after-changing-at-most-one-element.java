class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        int[] left = new int[n];
        left[0] = 1;
        left[1] = 2;
        int ans = 2;

        for (int i = 2; i < n; i++) {
            long d1 = (long) nums[i - 1] - nums[i - 2];
            long d2 = (long) nums[i] - nums[i - 1];
            if (d1 == d2) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
            ans = Math.max(ans, left[i]);
        }

        int[] right = new int[n];
        right[n - 1] = 1;
        right[n - 2] = 2;

        for (int i = n - 3; i >= 0; i--) {
            long d1 = (long) nums[i + 1] - nums[i];
            long d2 = (long) nums[i + 2] - nums[i + 1];
            if (d1 == d2) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
            ans = Math.max(ans, right[i]);
        }

        // Case 1 & 2: Replace an element to extend either a left or right run by 1
        for (int i = 0; i < n; i++) {
            if (i > 0) {
                ans = Math.max(ans, left[i - 1] + 1);
            }
            if (i + 1 < n) {
                ans = Math.max(ans, right[i + 1] + 1);
            }
        }

        // Case 3: Replace nums[i] to bridge left and right with common difference d
        for (int i = 1; i < n - 1; i++) {
            long span = (long) nums[i + 1] - nums[i - 1];
            if (span % 2 == 0) {
                long d = span / 2;

                int takeLeft = 1;
                if (i >= 2 && (long) nums[i - 1] - nums[i - 2] == d) {
                    takeLeft = left[i - 1];
                }

                int takeRight = 1;
                if (i + 2 < n && (long) nums[i + 2] - nums[i + 1] == d) {
                    takeRight = right[i + 1];
                }

                ans = Math.max(ans, takeLeft + 1 + takeRight);
            }
        }

        return ans;
    }

}