class Solution {
    public int minimumBuckets(String hamsters) {
        int i = 0;
        int food = 0;
        int n = hamsters.length() - 1;
        while(i<=n){
            if (hamsters.charAt(i) == 'H') {
                if (i < n && hamsters.charAt(i + 1) == '.') {
                    food++;
                    i += 3;
                } 
                else if (i > 0 && hamsters.charAt(i - 1) == '.') {
                    food++;
                    i++;
                } 
                else {
                    return -1;
                }
            } 
            else
                i++;
        }

        return food;
    }
}