class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            int ele = target-nums[i];
            if(map.containsKey(ele)){
                return new int[]{map.get(ele),i};
            }
            map.put(nums[i],i);
        }
        return new int[]{-1,-1};
    }
        // 1. IF ANSWER IS FIND THEN ALSO WE HAVE TO TRAVERSE IT COMPLETE
        // 2. MAKINNG DIFFERENT ARRAY TO GIVE RETURN TYPE
        // 3. IF NO OUTPUT IS PRESENT THEN THERE IS NO VALID ANSWER 
        /*
        HashMap<Integer,Integer> map =  new HashMap<>();
        int[] ans = new int[2];
        for(int i = 0; i<nums.length; i++){
            if(map.containsKey(target - nums[i])) {
                ans[0] = map.get(target-nums[i]);
                ans[1] = i;
            }
            map.put(nums[i],i);
            
        }
        return ans;
    }
    */
    //public int[] twoSum(int[] nums, int target) {
       /* for(int i=0;i<nums.length-1 ; i++){
            for(int j=i+1 ; j<nums.length ; j++){
                if(nums[i] + nums[j] == target)  return new int[]{i,j};
            }
        }
        return new int[]{-1 , -1};*/
  //  }
}