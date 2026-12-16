class Solution {
    public void moveZeroes(int[] nums) {
        int i = 0; 
        int j = 0;
        while(j<nums.length){
            if(i!=j){
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
            }
            if(nums[i]!=0) i++;
            j++;
        }
    }
}