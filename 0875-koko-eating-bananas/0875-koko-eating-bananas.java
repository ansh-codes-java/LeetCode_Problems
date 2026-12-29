class Solution {
    public boolean isValidBanana(int[] piles, long banana, int h){
        int n = piles.length;

        long actualHours = 0;
        for(int i=0; i<n; i++){
            actualHours+=piles[i]/banana;

            if(piles[i]%banana != 0){
                actualHours++;
            }
        }
        return actualHours <= h;
    }
    public int minEatingSpeed(int[] piles, int h) {
        int n = piles.length;
        int max = piles[0];
        for(int ele : piles) max = Math.max(ele,max);

        long st = 1;
        long end = max;

        long ans = 0;
        while(st<=end){
            long mid = st+(end-st)/2;
            if(isValidBanana(piles, mid, h)){
                ans = mid;
                end = mid-1;
            }
            else st = mid+1;
        }
        return (int)ans;
    }
    /*public boolean isValidBanana(int[] piles, long banana, int h){
        int n = piles.length;

        long hours = 0;
        for(int i=0; i<n; i++){
            if(piles[i]<=banana){
                hours++;
            }
            else{
                hours+=((long)piles[i]+banana-1)/banana;
            }

            if(hours>h) return false;
        }
        return true;
    }*/
}