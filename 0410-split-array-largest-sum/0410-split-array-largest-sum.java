class Solution {
    public boolean isValidAllocation(int[] arr, long mid, int k){
        int studcnt = 1;
        long sum = 0;
        for(int i=0; i<arr.length; i++){
            if(sum+arr[i]<=mid){
                sum+=arr[i];
            }
            else{
                studcnt++;
                sum=0;
                if(studcnt>k || arr[i]>mid) return false;
                sum+=arr[i];
            }
        }
        return true;
    }
    public int splitArray(int[] arr, int k) {
         if(k>arr.length) return -1;
        long total = 0;
        int max=arr[0];
        for(int i=0; i<arr.length; i++){ 
            total+=arr[i];
            max=Math.max(max,arr[i]);
        }
        long i=max; 
        long j=total;
        
        long ans=-1;
        
        while(i<=j){
            long mid=i+(j-i)/2;
            if(isValidAllocation(arr, mid, k)){
                ans=mid;
                j=mid-1;
            }
            else{
                i=mid+1;
            } 
        }
        return (int)ans;
    }
}