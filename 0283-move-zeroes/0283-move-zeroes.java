class Solution {
    public void swap(int i, int j, int[] nums){
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
    public void moveZeroes(int[] nums) {
        int n = nums.length-1;
        
        for(int i=0; i<n; i++){
            int swapcnt = 0;
            for(int j=0; j<n-i; j++){
                if(nums[j]==0) swap(j,j+1,nums);
                swapcnt++;
            }
            if(swapcnt == 0) break;
        }
    }
    // public void moveZeroes(int[] nums) {
    //     int i = 0; 
    //     int j = 0;
    //     while(j<nums.length){
    //         if(i!=j){
    //             int temp = nums[i];
    //             nums[i] = nums[j];
    //             nums[j] = temp;
    //         }
    //         if(nums[i]!=0) i++;
    //         j++;
    //     }
    // }
}