class Solution {
    public int[] arrayRankTransform(int[] arr) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int[] nums = arr.clone();
        Arrays.sort(nums);
        int i = 1;
        for(int ele : nums){
            if(!map.containsKey(ele)){
                map.put(ele,i);
                i++;
            }    
        }
        for(int j=0; j<nums.length; j++){
            arr[j]=map.get(arr[j]);
        }
        return arr;
    }
}