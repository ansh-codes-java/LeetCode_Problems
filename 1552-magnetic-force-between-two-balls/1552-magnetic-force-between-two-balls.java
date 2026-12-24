class Solution {
    public boolean isValidArrangement(int[] position, int tar, int m){
        int n = position.length;

        int currBall = 1;
        int lastPos = position[0];

        for(int i=1; i<n; i++){
            if((position[i]-lastPos)>=tar){
                lastPos=position[i];
                currBall++;
                
                if(currBall==m) return true;
            }
        }
        return false;
    }
    public int maxDistance(int[] position, int m) {
        Arrays.sort(position);
        int n = position.length;

        int st = 0;
        int end = position[n-1]-position[0];

        int ans = -1;
        while(st<=end){
            int mid = st + (end-st)/2;

            if(isValidArrangement(position, mid, m)){
                ans = mid;
                st = mid+1;
            }
            else end = mid-1;
        }
        return ans;
    }
}