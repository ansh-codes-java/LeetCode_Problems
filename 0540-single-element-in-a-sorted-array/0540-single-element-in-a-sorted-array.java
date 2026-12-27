class Solution {
    public int singleNonDuplicate(int[] nums) {
        int n = nums.length;
        int st = 0;
        int end = n-1;

        while(st<=end){
            int mid = st+(end-st)/2;

            if(st==end) return nums[mid];

            int prev = -1;
            if(mid-1>=0){
                prev=nums[mid-1];
            }

            int next = -1;
            if(mid+1<n){
                next=nums[mid+1];
            }

            if(nums[mid] != prev && nums[mid] != next) return nums[mid];
            else if((mid%2==0 && mid<n-1 && nums[mid]==next) || (mid%2!=0 && mid>0 && prev==nums[mid])){
                st = mid+1;
            }
            else end = mid-1;
        }
        return -1;
    }
}