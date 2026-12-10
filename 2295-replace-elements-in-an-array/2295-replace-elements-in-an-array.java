class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0; i<nums.length; i++){
            map.put(nums[i],i);
        }

        for(int[] operation : operations){
            int oldVal = operation[0];
            int newVal = operation[1];

            int idx = map.get(oldVal);

            map.remove(oldVal);
            map.put(newVal,idx);

            nums[idx]=newVal;
        }
        return nums;

        // First Attempt 
        // HashMap<Integer,Integer> map = new HashMap<>();
        // for(int i=0; i<nums.length; i++){
        //     map.put(nums[i],i);
        // }
        // for(int i=0; i<operations.length; i++){
        //     if(map.containsKey(operations[i][0])){
        //         int ele = map.remove(operations[i][0]);
        //         map.put(operations[i][1],ele);
        //     }
        // }
        // for(int ele : map.keySet()){
        //     nums[map.get(ele)] = ele;
        // }
        // return nums;
    }
}