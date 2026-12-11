class Solution {
   public int[] productExceptSelf(int[] nums) {
        int[] pre = new int[nums.length];
        pre[0] = 1;
        pre[1] = nums[0];
        for(int i = 2 ; i < nums.length; i++){
            pre[i] = pre[i-1]*nums[i-1];
        }
        int[] ans = new int[nums.length];
        int suf = 1;
        for(int i = nums.length-1; i >= 0 ; i--){
            
            ans[i] = pre[i]*suf;
            suf*=nums[i];
        }
        
        return ans;
    }
}