class Solution {
    public int peakIndexInMountainArray(int[] arr) {
        int lo=0; 
        int hi=arr.length-1;
        while(lo<=hi){
            int mid=lo+(hi-lo)/2;
            if(mid>=1 && mid<arr.length-1 && arr[mid]>arr[mid-1] && arr[mid]>arr[mid+1]) return mid;
            else if(arr[mid]<arr[mid+1]) lo=mid+1;
            else hi=mid-1;
        }
        return -1;
    }
    // IN O(n) Time Complexity
    //public int peakIndexInMountainArray(int[] arr) {
    //     int idx = 0;
    //     for(int i=0; i<arr.length; i++){
    //         if(arr[i]>arr[idx]) idx=i;
    //     }
    //     return idx;
    // }
}