class Solution {
    public long maxProduct(int[] nums) {
        long a = 0; 
        long b = 0;
        for(int ele : nums){
            if(Math.abs(ele)>a){
                b=a;
                a=Math.abs(ele);
            }
            else if(Math.abs(ele)>b){
                b=Math.abs(ele);
            }
        }
        return 100000L*a*b;
    }
}