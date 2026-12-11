class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(), m = t.length();
        if (n > m) return false;

        // pref[i] = earliest index in t matching s[0..i]
        int[] pref = new int[n];
        for (int i = 0, j = 0; i < n; i++, j++) {
            while (j < m && t.charAt(j) != s.charAt(i)) j++;
            pref[i] = j;
        }
        if (pref[n - 1] < m) return true; // Already a subsequence

        // suff[i] = latest index in t matching s[i..n-1]
        int[] suff = new int[n];
        for (int i = n - 1, j = m - 1; i >= 0; i--, j--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) j--;
            suff[i] = j;
        }

        // Try replacing s[i]
        for (int i = 0; i < n; i++) {
            int L = (i == 0) ? -1 : pref[i - 1];
            int R = (i == n - 1) ? m : suff[i + 1];
            if (L + 1 < R && L < m && R >= 0) return true;
        }
        return false;
    }
}