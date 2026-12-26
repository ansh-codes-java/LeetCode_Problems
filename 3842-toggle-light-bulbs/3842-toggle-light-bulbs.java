class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        ArrayList<Integer> ans = new ArrayList<>();
        
        int[] bulb = new int[101];
        for(int ele : bulbs){
            if(bulb[ele]==0) bulb[ele]=1;
            else bulb[ele]=0;
        }

        for(int i=0; i<bulb.length; i++){
            if(bulb[i]==1) ans.add(i);
        }
        return ans;
    }
}