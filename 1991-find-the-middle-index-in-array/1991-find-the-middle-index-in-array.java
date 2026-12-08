class Solution {
    public int findMiddleIndex(int[] nums) {
        int sum = 0;
        for(int ele : nums){
            sum+=ele;
        }
        int leftSum = 0;
        for(int i = 0; i<nums.length; i++){
            int rightSum = sum-leftSum-nums[i];
            if(leftSum == rightSum) return i;
            leftSum+=nums[i];
        }
        return -1;
    }
}