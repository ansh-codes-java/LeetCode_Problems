class Solution {
    public boolean isValidTime(int[] time, long maxTime, int n){
        long len = time.length;
        
        long tripcnt = 0;
        
        for(int i=0; i<len; i++){
            tripcnt+=(maxTime/time[i]);
            
            if(tripcnt>=n) return true;
        }
        return false;
    }
    public long minimumTime(int[] time, int totalTrips) {
        long n = time.length; 
        
        long max=time[0];
        for(int ele : time) max=Math.max(max,ele);
        
        long st=0;
        long end=max*totalTrips;
        
        long ans = -1;
        while(st<=end){
            long mid = st+(end-st)/2;
            
            if(isValidTime(time, mid, totalTrips)){
                ans = mid;
                end = mid-1;
            }
            else st = mid+1;
        }
        return ans;
    }
}