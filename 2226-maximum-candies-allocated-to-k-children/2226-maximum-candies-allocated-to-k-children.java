class Solution {
    public boolean isValidDistribution(int[] candies, long mid, long k){
        int n = candies.length;

        long studentCount = 0;
        for(int i=0; i<candies.length; i++){
            studentCount += candies[i]/mid;
        }
        return studentCount >= k;
    }
    public int maximumCandies(int[] candies, long k) {
        int n = candies.length;

        long total = 0; 
        long max = candies[0];
        for(int ele : candies){
            total += ele;
            max = Math.max(ele,max);
        }
        if(total<k) return 0;

        long st = 1; 
        long end = max;

        long ans = 0;
        while(st<=end){
            long mid = st+(end-st)/2;
            if(isValidDistribution(candies, mid, k)){
                ans = mid;
                st = mid+1;
            }
            else end = mid-1;
        }
        return (int)ans;
    }
}