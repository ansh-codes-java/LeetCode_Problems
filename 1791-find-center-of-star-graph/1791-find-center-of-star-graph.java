class Solution {
    public int findCenter(int[][] edges) {
        HashMap<Integer,Integer> map = new HashMap<>();

        int ans = 0;
        for(int[] arr : edges){
            map.put(arr[0],map.getOrDefault(arr[0],0)+1);

            map.put(arr[1],map.getOrDefault(arr[1],0)+1);
        }

        for(int ele : map.keySet()){
            if(map.get(ele)==edges.length) ans = ele;
        }

        return ans;
    }
}