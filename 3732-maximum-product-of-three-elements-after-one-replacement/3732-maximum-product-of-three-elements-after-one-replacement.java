class Solution {
    public long maxProduct(int[] nums) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        int negcnt = 0;
        int k = 3;
        for(int ele : nums){
            pq.add(Math.abs(ele));
            if(pq.size()>k-1) pq.remove();
        }
        long ans = 1;
        for(int ele : pq){
            if(ele<0) negcnt++;
            ans*=ele;
        }
        ans*=100000;
        return ans;
    }
}