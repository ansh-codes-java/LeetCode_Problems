class Solution {
    public long maxProduct(int[] nums) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int ele : nums){
            pq.add(Math.abs(ele));
            if(pq.size()>2) pq.remove();
        }
        long ans = 1;
        ans*=pq.remove();
        ans*=pq.remove();
        ans*=100000;
        return ans;
    }
}