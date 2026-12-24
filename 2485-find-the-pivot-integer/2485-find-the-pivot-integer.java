class Solution {
    public int pivotInteger(int n) {
        // Using Binary Search
        int total = n*(n+1)/2;
      
        int lo = 1;
        int hi = n;

        while(lo<=hi){
            int mid = lo+(hi-lo)/2;

            int leftSum = mid*(mid+1)/2;
            int rightSum = total-leftSum+mid;

            if(leftSum == rightSum) return mid;
            else if(leftSum < rightSum){
                lo=mid+1;
            }
            else hi=mid-1;
        }
        return -1;
        
    }
    /*// BRUTE FORCE
    public int pivotInteger(int n) {
        int[] suff = new int[n+1];
        int tot=0;
        suff[n]=n;
        for(int i= n-1; i>=1; i--) suff[i]=i+suff[i+1];
        for(int i=1; i<=n; i++){
            tot+=i;
            if(tot==suff[i]) return i;
        }
        return -1;
    }
    */
}