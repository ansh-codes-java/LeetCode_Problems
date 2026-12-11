class Solution {
   public int[] productExceptSelf(int[] nums) {
        int zerocnt = 0;
        int prod = 1;
        for(int ele : nums){
            if(ele==0){
                zerocnt++;
            }
            else prod*=ele;
        }
        for(int i=0; i<nums.length; i++){
            if(zerocnt==1 && nums[i]==0) nums[i]=prod;
            else if(zerocnt==1 && nums[i]!=0) nums[i]=0;
            else if(zerocnt>=2) nums[i]=0;
            else nums[i]=prod/nums[i];
        }

        return nums;
        // int[] pre = new int[nums.length];
        // pre[0] = 1;
        // pre[1] = nums[0];
        // for(int i = 2 ; i < nums.length; i++){
        //     pre[i] = pre[i-1]*nums[i-1];
        // }
        // int[] ans = new int[nums.length];
        // int suf = 1;
        // for(int i = nums.length-1; i >= 0 ; i--){
            
        //     ans[i] = pre[i]*suf;
        //     suf*=nums[i];
        // }
        
        // return ans;
    }
}